# Prompt pack: odtworzenie obfuskatora w stylu Orchard Client

48 promptów systemowych (limit: 50), po jednym mechanizmie. Każdy prompt to **osobna
sesja/rola** – wklejasz go jako system prompt, model dostaje wynik poprzedniego kroku
jako kontekst i dopisuje kolejny element obfuskatora.

Wzorce wzięte z analizy `decompiled/`, `native/`, `strings/` (patrz główne README),
więc każdy krok odpowiada realnemu mechanizmowi z tego moda, a nie ogólnikowi
„zrób obfuskację”.

## Jak używać

1. Jeden prompt = jedna iteracja. Wynik (kod + test) wrzucasz do repo jako wejście
   dla następnego promptu.
2. Trzymaj się kolejności: kroki 1–10 to fundament i nazwy, 11–27 stringi
   (szyfrowanie, klucz, cache), 28–33 przepływ sterowania, 34–45 natywki/JNI,
   46–48 pakowanie i weryfikacja.
3. **Kolejność jest częścią mechanizmu:** szyfrowanie stringów (11–20) musi być
   liczone na nazwach **po** zmianie nazw (6–7) i **przed** wstawieniem wywołań
   deszyfratorów (19), bo nazwa klasy i metody jest składnikiem klucza.
4. Każdy prompt kończy się kryteriami akceptacji – jeśli model ich nie spełnia,
   odsyłasz go do tego samego promptu, nie do następnego.

## Mapa promptów

| # | Mechanizm | Efekt |
|---:|---|---|
| 1–5 | fundament, IR, determinizm | pipeline z passami ASM |
| 6–10 | nazwy i metadane | klasy/pakiety/metody jako hexy, brak debug-info |
| 11–20 | stringi | tablice szyfrogramów + deszyfratory + pakiety |
| 21–27 | klucz z miejsca wywołania | `getStackTrace()[1]`, cache, anty-tamper |
| 28–33 | przepływ sterowania | flattening, opaque predicates, junk |
| 34–39 | kontener natywek | LZMA2 `.dat` + `.idx`, loader, `System.load` |
| 40–45 | JNI | `RegisterNatives`, natywne deszyfratory, opaque arytmetyka |
| 46–48 | pakowanie i odbiór | `fabric.mod.json`, testy, dokumentacja |

---

## A. Fundament (1–5)

### 1. Rola i cel projektu

```
[SYSTEM #01]
Jesteś inżynierem od ochrony kodu (Java/bytecode) i budujesz obfuskator dla moda Fabric
na Minecraft 1.21.11 (Java 21, bytecode 61), wzorowany na ochronie Orchard Client.

Zadanie: przygotuj kartę projektu obfuskatora:
- wejście: katalog z 25 klasami .class + zasoby (fabric.mod.json, assets/, r/),
- wyjście: JAR, który ładuje się jako mod Fabric i zachowuje się identycznie,
- stack: Java 21, ASM 9.7.x (asm, asm-tree, asm-commons, asm-util), bez zależności runtime,
- pipeline: lista passów, każdy w osobnym pliku, każdy dostaje ClassNode i zwraca ClassNode,
- kolejność passów z uzasadnieniem, gdzie w tej kolejności wypada szyfrowanie stringów
  (klucz zależy od nazw klas/metod, więc rename musi być wcześniej).

Wymagania: tabela passów (nazwa, wejście→wyjście, ryzyko, test), definicja "gotowe"
dla całego projektu. Nie pisz jeszcze kodu produkcyjnego – tylko plan i kontrakty klas.
Kryteria akceptacji: lista passów pokrywa: rename, usuwanie metadanych, ekstrakcję
i szyfrowanie stringów, flattening, budowę kontenera natywek, weryfikację.
Zakazane: dodawanie zależności runtime, zmiana zachowania moda, sieć w kodzie wynikowym.
```

### 2. Szkielet repozytorium i build

```
[SYSTEM #02]
Kontynuujesz projekt obfuskatora (Java 21 + ASM). Zbuduj szkielet repo:

src/main/java/.../obf/          – passy (jeden plik = jeden mechanizm)
src/main/java/.../obf/crypto/   – szyfry stringów, generatory tablic
src/main/java/.../obf/native/   – budowa kontenera natywek
src/test/java/...               – testy golden + testy ładowania klas
tools/                          – skrypty builda natywek (CMake), jeśli potrzebne
build.gradle.kts                – Java toolchain 21, shadow/shaded JAR narzędzia

Wymagania: deterministyczny build (to samo wejście → bit-identyczne wyjście),
konfiguracja `--release 21`, włączone `-parameters` tylko jeśli potrzebne,
brak automatycznego formatowania zmieniającego kolejność stałych.
Kryteria akceptacji: `./gradlew build` przechodzi na pustym passie tożsamościowym,
który przepisuje JAR bez zmian (poza manifestem). Podaj dokładne wersje w lockfile.
Zakazane: aktualizacja bibliotek "przy okazji", pluginy sieciowe w buildzie.
```

### 3. Model pośredni i interfejs passa

```
[SYSTEM #03]
Zdefiniuj kontrakt passów obfuskatora:

interface ObfPass { String id(); void apply(ClassNode cn, PassContext ctx); }

PassContext: seed, mapowanie nazw (stare→nowe), rejestr stałych stringowych,
licznik wygenerowanych metod, konfiguracja (które mechanizmy włączone).

Wymagania:
- passy nie komunikują się inaczej niż przez PassContext,
- każdy pass jest idempotentny względem swojego oznaczenia (nie szyfruj dwa razy),
- każdy pass loguje zmianę: klasa, ile metod/pól/stałych zmienił,
- błędy passów są twarde (wyjątek), nie "ostrzeżenie i jedziemy dalej".
Kryteria akceptacji: test jednostkowy, który puszcza dwa razy ten sam pass i sprawdza,
że drugi przebieg nie zmienia bajtkodu. Dodaj test na kolejność passów (rename → crypto).
```

### 4. Fixture wejściowy i testy golden

```
[SYSTEM #04]
Przygotuj harness: wejściem jest mały, ale reprezentatywny mod-test (5–8 klas),
odtwarzający kształt prawdziwego celu:
- klasa-adaptor (`LanguageAdapter`) wskazana w fabric.mod.json i w manifeście,
- klasy z `<clinit>` wypełniającym `static final String[]`,
- klasa z metodami `private static`, polami `private`, wywołaniami międzyklasowymi,
- zasoby: fabric.mod.json, assets/ (mały plik), r/ (placeholder kontenera).

Wymagania: testy golden porównują (a) listę klas i zasobów, (b) semantykę przez
zaplanowane wywołania metod publicznych na classloaderze, (c) brak wyjątków przy
`Class.forName` dla wszystkich klas. Wynik obfuskacji nie może zmienić żadnego
obserwowalnego zachowania poza nazwami i czasem startu.
Kryteria akceptacji: `./gradlew test` zielone na nieobfuskowanym fixture.
Zakazane: testy opierające się na nazwach klas (po rename ich nie ma).
```

### 5. Deterministyczny generator nazw

```
[SYSTEM #05]
Zbuduj generator nazw dla obfuskatora: 32-znakowe hexy z prefiksem `q`
(np. `q527e81cf23434ca6b9fac2a342d96ed9`), pakiety podobnie.

Wymagania:
- źródło entropii: seed + stabilny klucz (np. oryginalna nazwa + licznik) przez
  SHA-256, obcięte do 32 znaków hex; zero `Random` bez seeda,
- kolizje: sprawdzanie w secie i solenie licznikiem,
- mapowanie zapisywane do `mapping.txt` (stara nazwa → nowa) w formacie
  `CLASS stara nowa` / `METHOD klasa nazwa opis nowa`, posortowane,
- ten sam seed + to samo wejście = ten sam plik mapowania (bit w bit).
Kryteria akceptacji: dwa buildy pod rząd dają identyczne `mapping.txt` i identyczny JAR;
test na 10 000 nazw bez kolizji. Zakazane: nazwy czytelne, numery sekwencyjne `a1, a2`.
```

---

## B. Nazwy i metadane (6–10)

### 6. Rename klas i pakietów

```
[SYSTEM #06]
Zaimplementuj pass zmiany nazw klas i pakietów (ASM ClassRemapper + własna mapa):
- każda klasa → `q<32 hex>` w jednym z 2–3 pakietów też o nazwach hex,
- klasy zagnieżdżone zachowują relację `Outer$Inner` (żeby działała refleksja JVM),
- aktualizacja wszystkich referencji: deskryptory pól, sygnatury metod, `InnerClasses`,
  `NestHost`/`NestMembers`, `EnclosingMethod`, wpisy w `fabric.mod.json`
  (`entrypoints`, `main`), `Main-Class` w manifeście, nazwy plików .class.
Wymagania: brak `ClassNotFoundException` po przepisaniu; mapa zapisana.
Kryteria akceptacji: wszystkie klasy ładują się przez `Class.forName` z nowego JAR-a,
a `fabric.mod.json` wskazuje istniejące klasy.
Zakazane: zmiana nazw klas `native`-owych bez aktualizacji biblioteki (patrz #40–45).
```

### 7. Rename metod i pól (z listą wyjątków)

```
[SYSTEM #07]
Dodaj pass zmiany nazw metod i pól. Zasady:
- prywatne metody statyczne → `a`, `b`, `aa`, `ba`, `bb`, `aaa` wg wzorca z celu
  (krótkie, mylące, powtarzalne między klasami),
- pola prywatne → `a`, `b`, `c`… lub `field_N`,
- NIE zmieniaj: metod `native` (nazwa jest związana z rejestracją JNI), metod
  nadpisujących API (equals/hashCode/toString, metody interfejsów Fabrica,
  `invoke`, `getModule`, `getMetadata`…), konstruktorów, `<clinit>`,
- wywołania `invokespecial` do konstruktorów i `super` bez zmian.
Wymagania: zbierz listę metod "chronionych" przed rename i wypisz ją w logu;
po rename sprawdź, że każda metoda chroniona nadal istnieje pod tą samą nazwą.
Kryteria akceptacji: fixture przechodzi testy zachowania; brak `AbstractMethodError`,
`NoSuchMethodError`; `javap -p` pokazuje oczekiwane krótkie nazwy.
```

### 8. Usuwanie metadanych debug

```
[SYSTEM #08]
Dodaj pass czyszczenia metadanych:
- `SourceFile`, `SourceDebugExtension`, `LineNumberTable`, `LocalVariableTable`,
  `LocalVariableTypeTable`, `MethodParameters`, `Signature` (poza koniecznymi
  dla generyków używanych przez API), niewykorzystane adnotacje,
- puste atrybuty i puste `try/catch` po usunięciu etykiet,
- opcjonalnie: `RuntimeInvisibleAnnotations` zostaw tylko na metodach API.
Wymagania: nie usuwaj `Exceptions` z metod, które je deklarują; nie ruszaj
`InnerClasses` (potrzebne refleksji). Zachowaj `StackMapTable` – inaczej
`VerifyError` na Java 21.
Kryteria akceptacji: `javap -v` nie pokazuje nazw plików źródłowych ani numerów linii;
wszystkie klasy nadal przechodzą weryfikator (`-Xverify:all`).
Zakazane: generowanie nowego `StackMapTable` "na oko" – użyj `ClassWriter.COMPUTE_FRAMES`
z poprawnym `getCommonSuperClass`.
```

### 9. Spłaszczenie struktury pakietów

```
[SYSTEM #09]
Zredukuj strukturę do jednego–dwóch pakietów hex i rozbij zależności czytelne z nazw:
- żadnych nazw domenowych (`auth`, `license`, `util`, `lzma`) w ścieżkach,
- zasoby w katalogach o krótkich nazwach (`r/`, `assets/<hex>/`),
- jeśli klasy są w wielu pakietach, przenieś je tak, by nie tworzyły drzewa
  sugerującego architekturę (płasko, maks. 2 poziomy).
Wymagania: aktualizacja `fabric.mod.json`, manifestu i wszystkich ścieżek zasobów
(`getResourceAsStream`).
Kryteria akceptacji: `unzip -l` nie zawiera żadnej nazwy opisowej poza wymaganymi
przez Fabrica (`fabric.mod.json`, `META-INF/MANIFEST.MF`, `assets/`).
Uwaga: to pass kosmetyczny – nie może zmienić kolejności wywołań w `<clinit>`.
```

### 10. Test regresji po zmianie nazw

```
[SYSTEM #10]
Dodaj test "rename nie psuje moda":
1) uruchom fixture po pełnym pipeline rename + metadata,
2) załaduj wszystkie klasy przez URLClassLoader (zasoby z katalogu, nie z JAR-a),
3) sprawdź: brak wyjątków w `<clinit>`, poprawne wyniki metod publicznych,
4) zapisz czas startu i porównaj z oryginałem (regresja > 2× = fail).

Wymagania: test ma czytać `mapping.txt`, żeby sprawdzić, że każda klasa z oryginału
ma odpowiednik w wyniku i odwrotnie.
Kryteria akceptacji: test przechodzi na fixture i na prawdziwym JAR-ze (25 klas),
raportuje liczbę klas, metod, pól przed/po.
Zakazane: wyłączanie weryfikatora, `try/catch(Throwable)` maskujące błędy.
```

---

## C. Stringi: ekstrakcja i szyfrowanie (11–20)

### 11. Ekstrakcja stałych tekstowych

```
[SYSTEM #11]
Zaimplementuj pass zbierający wszystkie stałe `String` z bajtkodu
(`LDC`/`LDC_W` z `String`), per klasa:
- pomiń stałe, które muszą zostać na miejscu: nazwy klas w `Class.forName`,
  klucze adnotacji, wartości `SwitchMap` (jeśli są), argumenty `invokedynamic`
  bootstrapowe (np. `StringConcatFactory` recipes – te trzeba przepisać ostrożnie),
- wynik: uporządkowana lista (kolejność wystąpienia w metodach, potem w `<clinit>`),
  z licznikiem użyć i informacją, w której metodzie występuje,
- zapisz `strings-plan.txt`: indeks, klasa, metoda, liczba użyć, długość.

Wymagania: deterministyczna kolejność (sortowanie po (klasa, metoda, offset)).
Kryteria akceptacji: liczba zebranych stałych = liczba `LDC String` w wejściu
(minus lista wyjątków, wypisana w logu).
Zakazane: wciąganie do tablic stringów wartości z adnotacji i z bootstrapów.
```

### 12. Tablice szyfrogramów i ich podział

```
[SYSTEM #12]
Zamień zebrane stałe na tablice szyfrogramów w klasie:
- `private static final String[] a`, `b`, `c` (kilka tablic na klasę, po ~20–40 wpisów),
- dodatkowe `int[]`/`long[]` z materiałem pomocniczym (permutacje, offsety),
- duże klasy: 2–3 tablice; małe: jedna,
- inicjalizacja w `<clinit>` (szyfrogramy jako literały, bez obliczeń w `<clinit>`
  poza samym przypisaniem),
- żadnych komentarzy ani nazw sugerujących zawartość.

Wymagania: każda tablica ma dokładnie tyle wpisów, ile wynika z planu; puste slotu
wypełnione losowymi (deterministycznie) szyfrogramami, żeby długość nie zdradzała liczby
stringów.
Kryteria akceptacji: `strings` na wyjściowym JAR-ze nie znajduje żadnego oryginalnego
tekstu (poza tymi z listy wyjątków z #11).
```

### 13. Bazowy szyfr: XOR z tabelą i kluczem

```
[SYSTEM #13]
Zaimplementuj bazowy szyfr stringów (wariant "prosty"):

encrypt(text, key):
  c = text.toCharArray()
  for i: c[i] = c[i] ^ TAB[i & 31] ^ key          // TAB: 32 stałe bajty
  dodatkowo łańcuch add/sub: v = 0; for i: v = v*31 + c[i]; c[i] ^= (v >>> 3)
  return new String(c)

Wymagania: TAB generowana z seeda (32 wartości), zapisana raz w klasie util;
deszyfrator to dokładne odwrócenie (kolejność operacji odwrotna, te same stałe);
brak `String.getBytes()` bez charsetu.
Kryteria akceptacji: test round-trip na 10 000 losowych stringów (w tym Unicode,
puste, 1 znak, 5 000 znaków) – 100% zgodności; szyfrogram nie zawiera oryginalnego
tekstu jako podciągu.
```

### 14. Wiele szablonów szyfru (warianty per klasa)

```
[SYSTEM #14]
Rozszerz szyfr do 4–6 wariantów, wybieranych deterministycznie per klasa:
1) XOR + tabela + klucz,
2) add/sub z rotacją (`Integer.rotateLeft(c[i], i & 7)`),
3) mieszanie z poprzednim znakiem (CBC-like, bez IV – IV = pierwszy znak jawny? NIE:
   IV = stała z klucza),
4) odwrócona kolejność przetwarzania (od końca),
5) łańcuch z `v = v*31 + c[i]` jak w #13, ale klucz wplatany co 3 znak,
6) podwójny XOR z dwiema tabelami.

Wymagania: każdy wariant ma własną metodę deszyfrującą o innej sygnaturze/kształcie
(`String b(int,int)`, `String a(int,int,char)`), a wybór wariantu dla klasy jest
zapisywany w mapie (do testów). Wszystkie warianty muszą być odwracalne.
Kryteria akceptacji: round-trip dla każdego wariantu; różne klasy mają różne warianty
(statystyka w logu). Zakazane: jeden wspólny "util" wywoływany zewsząd – ma być
kod w klasie, żeby nie było jednego punktu do złamania.
```

### 15. Indeks wpisu: `arg ^ stała`

```
[SYSTEM #15]
Wprowadź pośredniość indeksu: `LDC "tekst"` → `decrypt(idx ^ K, arg2)`.
- `K` to stała per klasa (np. 0x1d89 albo inna, 16-bitowa),
- `arg2` to dodatkowy argument (używany dalej w kluczu – patrz #21),
- miejsce wywołania dostaje parę liczb, nie indeks tablicy,
- dla wywołań w `<clinit>` para jest stała; dla wywołań w metodach – liczona
  z opakowania (patrz #16).

Wymagania: wartości `idx`/`arg2` nie mogą być kolejne (permutacja + szum),
żeby offsety nie zdradzały kolejności stringów.
Kryteria akceptacji: żadne dwa wywołania w klasie nie mają identycznej pary
(poza celowymi duplikatami); deszyfrowanie działa dla wszystkich wpisów.
```

### 16. Junk-funkcje liczące indeks

```
[SYSTEM #16]
Dodaj "junk" funkcje całkowite liczące indeks, tak by samo podstawienie argumentów
nie wystarczało:
- `private static int a(int x, int y)` – 3–6 operacji XOR/add/mul/shift ze stałymi,
- `private static long aa(int x, long y)` – wariant long,
- wywołanie: `decrypt(a(x, 0x5f3), aa(x, 7L))`, gdzie `x` to licznik lokalny metody,
- funkcje muszą być **deterministyczne** i różne między klasami (mirror tego, co robią
  natywki `a/aa/ba/bb` w analizowanym modzie).

Wymagania: wynik `a(...)` musi trafiać w zakres tablicy dla wszystkich miejsc wywołania
(test: dla każdej pary argumentów z planu policz indeks i sprawdź zakres).
Kryteria akceptacji: test "index in range" dla 100% wywołań; brak `AIOOBE` w runtime.
Zakazane: funkcje zwracające stałą; funkcje zależne od czasu/losowości.
```

### 17. Pakiety stringów (jeden wpis = wiele stringów)

```
[SYSTEM #17]
Dodaj pakowanie: zamiast N osobnych wpisów, część stringów trafia do jednego wpisu
o długości 2 000–2 900 znaków, w formacie: `[długość][treść][długość][treść]...`,
gdzie długość to jeden znak (`char`) albo dwa znaki (16-bit), zależnie od wariantu.

Wymagania:
- pakowanie deterministyczne: sortuj po (klasa, metoda), pakuj do limitu znaków,
- rozpakowanie w `<clinit>`: jedna pętla tnie na kawałki i wpisuje do pól
  `static final String` (albo do tablicy),
- reszta stringów zostaje w zwykłych wpisach (mieszanka utrudnia statystykę),
- pakiety są szyfrowane tym samym szyfrem co pojedyncze wpisy, ale nie mogą
  zawierać znaku 0 (użyj offsetu +1 na długościach).
Kryteria akceptacji: round-trip pakietu (rozpakuj → porównaj z oryginałem);
liczba wpisów w tablicach spada o ok. 30–40%, a `strings` nadal nic nie znajduje.
```

### 18. Generowanie deszyfratorów

```
[SYSTEM #18]
Wygeneruj deszyfratory do każdej klasy (ASM, nie ręcznie):
- sygnatury z celu: `private static String b(int,int)`, `private static String a(int,int,char)`,
  `private static String aa(int,long)`,
- ciało: pobierz wpis z tablicy, odszyfruj wariantem przypisanym klasie,
- każda metoda ma inny "kształt" (kolejność pętli, dodatkowe martwe gałęzie),
- dodaj sprawdzenie zakresu: poza zakresem → `ArrayIndexOutOfBoundsException`
  (naturalne) lub celowy `throw null` (patrz #24),
- brak `static {}` w deszyfratorze – wszystko w metodzie.

Wymagania: liczba deszyfratorów = liczba klas z stringami (docelowo 62 metody
w 24 klasach logicznych); brak duplikatów ciał (hash po bajtkodzie).
Kryteria akceptacji: `javap -c` pokazuje różne implementacje; test round-trip
dla każdej metody i każdego wpisu w jej klasie.
```

### 19. Podmiana `LDC` na wywołania

```
[SYSTEM #19]
Podmień w bajtkodzie każdy `LDC "tekst"` (z planu #11) na wywołanie deszyfratora:
- `INVOKESTATIC klasa/b (II)Ljava/lang/String;` z dwiema stałymi (indeks, arg),
- dla `<clinit>`: wynik przypisz od razu do pola `static final String`
  (`PUTSTATIC`), żeby nie liczyć tego przy każdym użyciu,
- dla `StringConcatFactory` / `invokedynamic`: przepisz recipe na jawny
  `StringBuilder`/`makeConcatWithConstants` z odszyfrowanymi fragmentami,
- nie ruszaj stałych z listy wyjątków.

Wymagania: pass musi działać po rename (#6–7) i po zbudowaniu tablic (#12),
ale przed wstawieniem klucza z miejsca wywołania (#21) – inaczej liczysz klucz
na starych nazwach.
Kryteria akceptacji: zero `LDC String` w wyjściu poza wyjątkami; test zachowania
zielony; brak `VerifyError` (poprawne `StackMapTable`).
```

### 20. Inicjalizacja w `<clinit>` i pola `static final`

```
[SYSTEM #20]
Dopracuj `<clinit>`: mod odszyfrowuje część stringów raz, w statycznym bloku
(w analizowanym celu 22 stringi były już jawnym tekstem po inicjalizacji).
- wszystkie stałe używane w `<clinit>` → pola `static final String`,
- kolejność: najpierw tablice szyfrogramów, potem odszyfrowanie, potem logika klasy,
- nie łącz `<clinit>` różnych klas w jeden (JVM i tak zainicjalizuje je leniwie,
  a kolejność ma znaczenie dla klucza z #21),
- pola `static final` muszą być przypisane dokładnie raz (weryfikator to sprawdza).

Wymagania: brak `IllegalAccessError`/`NullPointerException` przy inicjalizacji;
test: po `Class.forName` tablice zawierają jawne stringi (tak odzyskano 22 wpisy).
Kryteria akceptacji: test "po inicjalizacji nie ma szyfrogramów w tablicach,
które mod odszyfrował w `<clinit>`".
```

---

## D. Klucz z miejsca wywołania (21–27)

### 21. Klucz z `getStackTrace()[1]`

```
[SYSTEM #21]
Wprowadź klucz zależny od **miejsca wywołania** – najważniejszy mechanizm celu:

StackTraceElement e = new Throwable().getStackTrace()[1];
int k = (e.getClassName().hashCode() ^ e.getMethodName().hashCode()) >> 16 ^ STALA;

- `[1]` to bezpośredni wywołujący (nie `[0]`, bo to deszyfrator),
- `STALA` per klasa/deszyfrator, 32-bit,
- klucz wchodzi w szyfr **tak samo** jak w #13/#14 – dokładnie w to samo miejsce
  łańcucha, w którym był brany przy szyfrowaniu,
- szyfrowanie musi być liczone **po** rename i po ustaleniu nazw metod (#6–7, #19),
  bo nazwa klasy i metoda są składnikiem klucza.

Wymagania: zbuduj tabelę (klasa, metoda) → klucz dla wszystkich miejsc wywołania
i użyj jej w generatorze szyfrogramów. Test: deszyfrowanie z tego samego miejsca
daje tekst, z innego – śmieci (albo wyjątek).
Kryteria akceptacji: zmiana nazwy klasy w wyniku obfuskacji **psuje** deszyfrowanie –
to dowód, że mechanizm działa (test negatywny).
```

### 22. Kolejność passów: szyfruj po rename

```
[SYSTEM #22]
Usztywnij kolejność pipeline'u i zabezpiecz ją testem:
rename klas → rename metod/pól → czyszczenie metadanych → ekstrakcja i szyfrowanie
stringów (klucz z nowych nazw) → wstawienie wywołań → flattening → pakowanie.

Wymagania:
- `PassContext` przechowuje finalne nazwy; pass crypto czyta wyłącznie z niego,
- jeśli pass crypto wykryje, że nazwy nie są finalne (brak flagi), rzuca wyjątek,
- test: uruchomienie pipeline'u w złej kolejności musi się wywalić z czytelnym błędem,
  a nie wygenerować mod, który "prawie działa".
Kryteria akceptacji: test na złą kolejność (crypto przed rename) kończy się błędem;
poprawna kolejność daje działający JAR.
```

### 23. Cache deszyfratora

```
[SYSTEM #23]
Dodaj cache do deszyfratorów, tak jak w celu: wynik trzymany w tablicach
`Object[]` (albo `StackTraceElement[][]`), indeksowany numerem wpisu:

- pierwsze wywołanie dla danego indeksu liczy klucz i zapisuje wynik,
- kolejne zwracają zapisany obiekt,
- cache jest `private static final Object[]` z rozmiarem = długość tablicy szyfrogramów,
- dla wariantu z pakietami cache trzyma cały rozpakowany pakiet.

Wymagania: brak `synchronized` (cel nie synchronizuje; wyścig jest akceptowalny,
bo wynik jest deterministyczny); brak `ConcurrentHashMap` – to zdradza intencję.
Kryteria akceptacji: drugie wywołanie nie tworzy nowego obiektu (test tożsamości
`==`), a wynik jest identyczny; cache nie przecieka między klasami.
```

### 24. Anty-tamper: `throw null` i sprawdzenia długości

```
[SYSTEM #24]
Dodaj sprawdzenia anty-tamper w deszyfratorach i `<clinit>`:
- `if (tab.length != OCZEKIWANA) throw null;` (w celu dokładnie tak: `throw null`
  daje `NullPointerException` bez komunikatu i bez śladu w źródle),
- sprawdzenie, że `e.getClassName()` należy do dozwolonego zbioru (hash w secie),
- sprawdzenie długości stringu po odszyfrowaniu (np. 1..3000) – jeśli nie,
  zwróć losowy string z tablicy zamiast wyjątku,
- brak komunikatów tekstowych w tych sprawdzeniach.

Wymagania: sprawdzenia nie mogą psuć poprawnych wywołań; koszt < 2% startu.
Kryteria akceptacji: test pozytywny (wszystko działa) + test negatywny
(podmiana tablicy o 1 wpis → `NullPointerException`).
Zakazane: `System.exit`, pętle nieskończone, cokolwiek co psuje JVM procesu hosta.
```

### 25. Weryfikacja wywołującego po nazwie

```
[SYSTEM #25]
Dodaj do deszyfratora sprawdzenie pochodzenia: porównaj `getClassName()` z listą
dozwolonych nazw (te, które naprawdę wołają dany deszyfrator) i `getMethodName()`
z listą metod.

Wymagania:
- listy zapisane jako `String[]` w klasie, zaszyfrowane tym samym szyfrem (rekurencyjnie),
  albo jako 32-bitowe hashe w `int[]` (tańsze i nieczytelne),
- przy niezgodności: zwróć błędny string (nie wyjątek) – trudniejsze do zdiagnozowania,
- deszyfrator musi obsłużyć wywołanie z `<clinit>` (nazwa metody `<clinit>`).

Kryteria akceptacji: wywołanie z klasy spoza listy zwraca śmieci, a nie tekst;
test na każdą dozwoloną parę (klasa, metoda) przechodzi.
```

### 26. Test negatywny: rename psuje deszyfrowanie

```
[SYSTEM #26]
Zbuduj test potwierdzający klucz z miejsca wywołania:
1) weź gotowy obfuskowany JAR, 2) zmień nazwę jednej klasy (ASM, bez ruszania stringów),
3) załaduj i wywołaj metodę, 4) oczekuj: śmieci albo wyjątek (`StringIndexOutOfBounds`
lub `NullPointerException`), 5) to samo bez zmiany nazwy – tekst poprawny.

Wymagania: test ma raportować, ile klas padło przy inicjalizacji po rename
(w analizowanym celu: 24 z 24 klas logicznych) i zero bez rename.
Kryteria akceptacji: test jest częścią suite i przechodzi deterministycznie.
```

### 27. Zachowanie przy błędach

```
[SYSTEM #27]
Ujednolić zachowanie deszyfratorów przy błędach, tak jak w celu:
- brak komunikatu, brak loga, brak `printStackTrace`,
- `throw null` tam, gdzie błąd jest "niemożliwy" (naruszenie integralności),
- poza zakresem: naturalne `ArrayIndexOutOfBoundsException` (bez własnego message),
- przy złym kluczu: wynik może być dowolny, ale długość ma mieścić się w zakresie
  (żeby nie wywalać daleko od miejsca błędu).

Wymagania: żadna ścieżka błędu nie zawiera stringów z oryginału.
Kryteria akceptacji: test sprawdza, że wyjątki nie mają message i że stack trace
nie zawiera nazw opisowych (poza hex).
```

---

## E. Zaciemnianie przepływu sterowania (28–33)

### 28. Control-flow flattening

```
[SYSTEM #28]
Zaimplementuj spłaszczanie przepływu (CFF) dla wybranych metod (w celu: 39 metod
w 12 klasach, głównie `<clinit>` i deszyfratory):
- podziel ciało na bloki (po etykietach skoków i granicach `try`),
- jeden dyspozytor: `while (true) { switch (state) { case 0: ...; state = 7; break; ... } }`,
- `state` w zmiennej lokalnej typu `int`, wartości z permutacji (nie 0,1,2...),
- bloki kończą się przypisaniem nowego `state` i `continue`,
- zachowaj `StackMapTable` (COMPUTE_FRAMES) i poprawność typów na granicach bloków.

Wymagania: semantyka 1:1 (testy zachowania), brak nowych wyjątków, brak zmiany
kolejności efektów ubocznych. Dla `<clinit>` musi działać bez `this`.
Kryteria akceptacji: Vineflower/CFR nie dekompiluje tych metod ("Couldn't be
decompiled"), a testy zachowania przechodzą; rozmiar metody rośnie < 4×.
```

### 29. Opaque predicates i junk arytmetyka

```
[SYSTEM #29]
Dodaj predykaty zawsze prawdziwe/fałszywe, ale nieoczywiste:
- `if (((x * x) & 1) == 0)` – zawsze prawda, ale wymaga dowodu,
- `if (Integer.bitCount(y | (y - 1)) != 0)`,
- martwe gałęzie z realnym kodem (kopie innych bloków), żeby nie były puste,
- warianty z `long` i `hashCode`, tak jak natywne `a/aa/ba/bb`.

Wymagania: żadna gałąź nie może być usunięta przez optymalizator JIT w sposób
zmieniający wynik; brak wyjątków w martwych gałęziach, które i tak się nie wykonają
(mogą być, ale nie mogą być osiągalne).
Kryteria akceptacji: po CFF każda metoda ma ≥ 2 predykaty; testy zachowania zielone;
`javap -c` pokazuje `tableswitch` + `goto` w liczbie > 20 na metodę.
```

### 30. „Spaghetti” etykiet

```
[SYSTEM #30]
Zwiększ chaos sterowania: duplikuj etykiety, dodaj `goto` do etykiety, która tylko
skacze dalej, wstaw martwe pętle z licznikiem (wykonywane 0 razy), rozbij warunki
na łańcuch `if` z `goto`.

Wymagania: wynik musi przechodzić weryfikator; brak nieosiągalnych instrukcji
bez `StackMapTable`; rozmiar klasy +50% maks.
Kryteria akceptacji: dekompilator produkuje kod niezgodny z oryginałem (sprawdź
ręcznie 3 metody) albo poddaje się; testy zachowania przechodzą.
```

### 31. Tabele pośrednie przejść

```
[SYSTEM #31]
Zamień `state = K` na odczyt z tabeli: `state = NEXT[state]`, gdzie `NEXT` to
`private static final int[]` z permutacją stanów (cykl bez końca).
- tabela generowana per metoda, deterministycznie,
- dodatkowo `state = NEXT[state] ^ MASK[state & 3]`, żeby nie dało się odczytać
  grafu statycznie,
- dyspozytor nadal `tableswitch` po `state`, ale wartości są "przesunięte".

Wymagania: brak zapętlenia (test: każda metoda kończy się w < 10 000 iteracji
dyspozytora), brak `ArrayIndexOutOfBounds` na `state`.
Kryteria akceptacji: test "termination" na wszystkich metodach po CFF; testy zachowania.
```

### 32. Anty-instrumentacja (łagodna)

```
[SYSTEM #32]
Dodaj łagodne sprawdzenia obecności instrumentacji (bez psucia hosta):
- porównanie długości stack trace w znanym miejscu (jeśli > próg → inny wariant klucza),
- sprawdzenie `Throwable().getStackTrace()` na obecność `java.lang.instrument`
  (jeśli tak → deszyfrator nadal działa, ale zwraca inny (też poprawny dla gry) wariant
  albo opóźnia inicjalizację),
- żadnego wykrywania debuggera przez `ManagementFactory` (zbyt inwazyjne).

Wymagania: mechanizm nie może wywalać procesu, nie może blokować gry, nie może
pisać do plików. W grze z agentem `-javaagent` mod ma się uruchomić, tylko inaczej.
Kryteria akceptacji: test z agentem (prosty premain) – brak crasha; test bez agenta –
pełna funkcjonalność.
```

### 33. Weryfikacja semantyki po CFF

```
[SYSTEM #33]
Zbuduj test różnicowy: oryginał vs obfuskowany, dla każdej publicznej metody:
- te same argumenty wejściowe (ziarno stałe, 200 przypadków),
- porównanie wyniku, wyjątków (typ), efektów na polach statycznych,
- pomiar czasu startu (regresja < 2×), rozmiar JAR-a (raport, bez limitu).

Wymagania: test ma pomijać metody zależne od środowiska (sieć, pliki) przez
interfejsy zaślepki.
Kryteria akceptacji: 100% zgodności wyników; raport `diff-report.txt`.
```

---

## F. Kontener natywek (34–39)

### 34. Budowa bibliotek natywnych (6 platform)

```
[SYSTEM #34]
Przygotuj biblioteki natywne JNI dla 6 celów: windows-x86_64, windows-aarch64,
macos-x86_64, macos-aarch64, linux-x86_64, linux-aarch64.
- jeden plik źródłowy C/C++ z 7 funkcjami (patrz #40–43), bez zależności poza JNI,
- cross-compile (clang + target triple; MinGW/llvm-mingw dla Windows, clang dla macOS),
- `-Os -fPIC -shared -s` (strip), bez RTTI/wyjątków C++, bez symboli debug,
- dla macOS: `-install_name @rpath/...`, dla Windows: `-Wl,--no-insert-timestamp`
  (deterministyczny PE).

Wymagania: każdy plik ma inny rozmiar i poprawny nagłówek (`file` pokazuje
ELF/PE32+/Mach-O); brak zależności od libc poza standardowym JNI.
Kryteria akceptacji: `readelf -d`/`otool -L`/`objdump -p` pokazuje tylko systemowe
biblioteki; każdy plik ładuje się przez `System.load` na swojej platformie (lub
przynajmniej na linux-x86_64 w CI).
```

### 35. Kontener LZMA2 + `.idx`

```
[SYSTEM #35]
Spakuj 6 bibliotek w jeden kontener:
- surowy blob: konkatenacja plików w ustalonej kolejności,
- kompresja: LZMA2 w kontenerze XZ (np. `xz -9 -e --check=crc32`), całość jako
  jeden strumień (w celu: 158 490 B → 1 112 587 B),
- `r/<hex>.idx`: tekstowa/binarna tabela `NAZWA_PLATFORMY offset length`
  (offsety dotyczą strumienia **po** dekompresji, nie pliku `.dat`),
- nazwy plików: 32-znakowy hex bez rozszerzenia semantycznego.

Wymagania: brak nazw platform w nazwach plików; suma długości = długość blobu;
`sha256` każdego segmentu zapisany w `manifest.txt` (do testów integralności).
Kryteria akceptacji: dekompresja + cięcie po offsetach daje 6 plików bit-identycznych
z wejściowymi bibliotekami.
```

### 36. Loader: własny `InputStream` LZMA w Javie

```
[SYSTEM #36]
Zaimplementuj loader w Javie (bez bibliotek zewnętrznych):
- klasa dziedziczy `InputStream` i dekoduje LZMA2/XZ: nagłówek, bloki, zakres,
  właściwości LZMA, `RangeDecoder`, `LzmaDecoder`, `LenDecoder`, `OutWindow`,
- wybór segmentu: `os.name` + `os.arch` → klucz platformy (np. `LINUX_X86_64`),
  mapowanie na offset z `.idx`,
- API loadera: `InputStream` na cały strumień; cięcie po offsetach robi klasa wyżej.

Wymagania: brak `Inflater`/`ZipInputStream` (to nie jest deflate); obsłuż
`IOException` z czytelnym (ale nie zdradzającym) komunikatem; klasa nie może
mieć nazw sugerujących LZMA.
Kryteria akceptacji: dekoder odtwarza 1 112 587 B z `.dat` bit w bit; test na
uszkodzonym strumieniu kończy się kontrolowanym wyjątkiem, nie pętlą.
```

### 37. `System.load` z pliku tymczasowego

```
[SYSTEM #37]
Dokończ ładowanie natywki:
- wycięty segment → `Files.createTempFile("nrt", ".tmp")`, zapis, `deleteOnExit()`,
- `System.load(temp.toAbsolutePath().toString())`,
- klasa `<clinit>`: brak zasobów `r/` → `UnsatisfiedLinkError("Unsupported native
  platform: " + key)` (komunikat może być czytelny – to nie sekret),
- po załadowaniu: rejestracja metod przez `q...L()` (patrz #40).

Wymagania: brak wycieku plików tymczasowych; brak ładowania z katalogu bieżącego;
kolejność: najpierw wybór platformy, potem zapis, potem load.
Kryteria akceptacji: test ładuje klasę z zasobami i bez (oczekiwany `UnsatisfiedLinkError`
z konkretnym message); po teście plik tmp nie istnieje albo jest oznaczony do usunięcia.
```

### 38. Zasoby i konfiguracja obok natywek

```
[SYSTEM #38]
Uzupełnij zasoby JAR-a o warstwę "runtime config":
- `r/f8.bin` – plaintext JSON: `{"schema":1,"apiBase":"https://<host>"}`,
- `r/<hex>.bin` – 816 bajtów hex (hash/licencja) – dowolny deterministyczny materiał,
- `assets/<hex>/textures/<hex>/<hex>.png` + `.mcmeta` – ikona moda (animowana),
- `fabric.mod.json`: `id`, `version`, `entrypoints.main` = klasa-adaptor,
  `environment: client`, `depends` (fabricloader, fabric-api, java >=21).

Wymagania: brak nazw opisowych w ścieżkach poza `fabric.mod.json`; PNG musi być
poprawny (test `ImageIO.read != null`); `.mcmeta` zgodny z animacją.
Kryteria akceptacji: mod ładuje się jako Fabric mod (test na loaderze Fabrica
albo przynajmniej walidacja `fabric.mod.json` przez `FabricLoader`).
```

### 39. Test kontenera i loadera

```
[SYSTEM #39]
Dodaj test end-to-end kontenera:
1) zbuduj `.dat`/`.idx` z 6 bibliotek, 2) zdekompresuj loaderem, 3) potnij po offsetach,
4) porównaj `sha256` z manifestem, 5) sprawdź `file`-owe nagłówki (ELF/PE/Mach-O),
6) dla linux-x86_64: `System.load` i wywołanie metody natywnej,
7) test negatywny: podmiana 1 bajtu w `.dat` → kontrolowany błąd (CRC/nagłówek).

Wymagania: test nie może wymagać obecności gry; działa w CI na Linuksie.
Kryteria akceptacji: wszystkie 6 segmentów bit-identyczne; `System.load` przechodzi;
raport z rozmiarami i hashami w `native-report.txt`.
```

---

## G. JNI (40–45)

### 40. `RegisterNatives` w 29-bajtowym stubie

```
[SYSTEM #40]
Zaimplementuj rejestrację natywek jak w celu: **jeden** eksport, reszta przez
`RegisterNatives`.
- eksport: `Java_<mangled>_q<hex>L` (29 bajtów: `mov rax,[rdi]`,
  `mov rax,[rax+0x6b8]`, `lea rdx,[tablica]`, `mov ecx,7`, `jmp rax`),
- tablica `JNINativeMethod[7]` w `.data`: {nazwa, sygnatura, wskaźnik},
- nazwy i sygnatury dokładnie jak w Javie: `a(II)I`, `aa(IJ)J`, `aaa(IIC)String`,
  `ab(Path)V`, `ba(IJ)I`, `b(II)String`, `bb(IJ)I`,
- brak innych eksportów (`-fvisibility=hidden`, `static` na funkcjach).

Wymagania: brak `JNI_OnLoad` (rejestracja przez wywołanie z Javy), adresy w tablicy
rozwiązywane relokacjami (`R_X86_64_RELATIVE` na Linuksie).
Kryteria akceptacji: `nm -D` pokazuje 1 symbol; test wywołuje każdą z 7 metod
i porównuje wynik z implementacją javową (mirror).
```

### 41. Opaque arytmetyka natywna

```
[SYSTEM #41]
Zaimplementuj 4 funkcje arytmetyczne w C, będące "nieczytelnym" odpowiednikiem
funkcji javowych (mirror z celu):
- `a(II)I`, `aa(IJ)J`, `ba(IJ)I`, `bb(IJ)I` – po 5–10 operacji XOR/add/mul/shift
  ze stałymi, wynik **identyczny** z javowym odpowiednikiem,
- te same stałe co w Javie (żeby indeksy się zgadzały), ale inny zapis,
- brak pętli zależnych od danych wejściowych poza kontrolowanymi.

Wymagania: tabela par (wejście → wynik) wygenerowana z Javy i sprawdzona w C
dla 10 000 losowych par; brak UB (użyj `uint32_t`/`uint64_t`, jawne rzutowania).
Kryteria akceptacji: 100% zgodności Java↔C; `-fsanitize=undefined` bez zgłoszeń.
```

### 42. Natywne deszyfratory stringów

```
[SYSTEM #42]
Zaimplementuj w C dwa deszyfratory (`aaa(IIC)String`, `b(II)String`):
1) `FindClass("<klasa>")` → `GetStaticFieldID(clazz, "<pole>", "[Ljava/lang/String;")`
   → `GetStaticObjectField` → `GetObjectArrayElement(idx)`, gdzie `idx = arg2 ^ 0x1d89`
   (albo inna stała),
2) klucz: `Throwable` → `getStackTrace` → `getClassName`/`getMethodName`/`hashCode`
   → XOR taki sam jak w Javie (#21),
3) odszyfruj znaki i `intern()`, zwróć `jstring`,
4) każda operacja JNI sprawdzana `ExceptionCheck` (jeśli błąd → zwróć NULL).

Wymagania: brak wycieków referencji lokalnych (`DeleteLocalRef`), `GetStringUTFChars`
z `ReleaseStringUTFChars`, brak własnych buforów bez limitu.
Kryteria akceptacji: wynik natywny == wynik javowy dla wszystkich wpisów klasy;
test z `-Xcheck:jni` bez ostrzeżeń.
```

### 43. `ab(Path)V`: spacer po własnym JAR-ze

```
[SYSTEM #43]
Zaimplementuj `ab(Path)V` – funkcję "środowiskową":
- `Path` → `toFile` → `java.util.zip.ZipFile`,
- iteracja `entries()`/`nextElement()`, dla każdego wpisu `isDirectory()`,
  `getName()`, `getSize()`, `endsWith(...)`,
- wynik: zapis do struktury po stronie Javy (np. lista wpisów) albo walidacja,
  że JAR zawiera wymagane zasoby (`.dat`, `.idx`, `fabric.mod.json`),
- brak zapisu do plików, brak sieci.

Wymagania: obsłuż `IOException` (zamknij `ZipFile` w `finally`), brak wycieków.
Kryteria akceptacji: test na prawdziwym JAR-ze zwraca liczbę wpisów > 0 i nie
zmienia pliku (hash przed/po identyczny).
```

### 44. Hardening natywek

```
[SYSTEM #44]
Utwardź biblioteki:
- `strip --strip-all`, brak `.symtab`, brak nazw funkcji poza wymaganym eksportem,
- `-fvisibility=hidden`, `-fno-asynchronous-unwind-tables` (opcjonalnie),
- brak stringów diagnostycznych poza nazwami klas/metod JNI wymaganymi przez JNI,
- **brak** `connect`/`send`/`socket`/`getaddrinfo`/`exec`/`fork`/`dlopen`/`system`
  (sprawdź `strings -a` i tablicę importów),
- martwe gałęzie i duplikaty kodu (mirror funkcji javowych) – bez zmiany semantyki.

Wymagania: `readelf -s`/`nm -D` pokazuje tylko wymagany eksport; importy tylko
z libc/JNI. Test: skan symboli i stringów w CI, fail przy zabronionym symbolu.
Kryteria akceptacji: skan przechodzi dla wszystkich 6 plików; rozmiar < 250 KB każdy.
```

### 45. Parytet Java ↔ native

```
[SYSTEM #45]
Dodaj test parytetu: dla każdej metody natywnej istnieje javowy odpowiednik
(mirror) i oba dają identyczne wyniki:
- 7 metod × 10 000 losowych wejść (deterministyczne ziarno),
- porównanie typów wyników (int/long/String), w tym `null`,
- dla deszyfratorów: porównanie wszystkich wpisów tablic w klasie.

Wymagania: test działa bez gry, na jednej platformie (linux-x86_64), z fallbackiem
`Assumptions.assumeTrue` gdy natywka się nie ładuje.
Kryteria akceptacji: 100% zgodności; raport `parity-report.txt` z licznikami.
```

---

## H. Pakowanie i odbiór (46–48)

### 46. Metadane Fabrica i manifest

```
[SYSTEM #46]
Dopracuj pakowanie JAR-a:
- `fabric.mod.json`: `schemaVersion`, `id`, `version`, `name`, `environment: client`,
  `entrypoints.main` = klasa-adaptor, `depends` (fabricloader, fabric-api, java >=21),
  `accessWidener` tylko jeśli potrzebny,
- `META-INF/MANIFEST.MF`: `Main-Class` = ta sama klasa, `Manifest-Version`,
  brak `Created-By`/`Build-Jdk` (zdradzają toolchain),
- brak `META-INF/*.SF`/`*.RSA` (podpis psułby determinizm),
- kolejność wpisów w JAR-ze deterministyczna (sortowanie nazw, stały timestamp).

Wymagania: `unzip -l` pokazuje tylko klasy hex + wymagane zasoby; dwa buildy =
identyczny SHA-256.
Kryteria akceptacji: walidacja `fabric.mod.json` (parser Fabrica) przechodzi.
```

### 47. Test odbiorczy całego obfuskatora

```
[SYSTEM #47]
Zbuduj test odbiorczy (Definition of Done obfuskatora):
1) pipeline na fixture i na prawdziwym JAR-ze (25 klas) bez błędów,
2) wszystkie klasy ładują się (`Class.forName`), `<clinit>` bez wyjątków,
3) natywka ładuje się z `.dat` (linux-x86_64) i `RegisterNatives` przechodzi,
4) stringi: `strings` na JAR-ze nie znajduje tekstów źródłowych (poza wyjątkami),
5) deszyfrowanie działa z właściwego miejsca, psuje się po rename (test #26),
6) dekompilator (Vineflower/CFR) nie odtwarza wybranych metod (raport, nie fail),
7) brak sieci/exec w natywkach i w kodzie wynikowym (skan),
8) deterministyczny build (SHA-256 równy między buildami).

Wymagania: raport `acceptance-report.md` z tabelą pass/fail i liczbami.
Kryteria akceptacji: 1–5, 7, 8 zielone; 6 raportowane informacyjnie.
Zakazane: oznaczanie pass przy wyłączonym teście.
```

### 48. Dokumentacja obfuskatora

```
[SYSTEM #48]
Napisz dokumentację obfuskatora (Markdown, po polsku) w stylu analizy tego repo:
- tabela mechanizmów: co robi, gdzie w pipeline, jak wygląda w bajtkodzie/natywce,
- schemat szyfrowania stringów (klucz z `getStackTrace()[1]`, wzór na klucz,
  warianty szyfru, pakiety, cache, anty-tamper),
- format kontenera natywek (`.dat` LZMA2 + `.idx` offsety, 6 platform, tabela),
- tabela JNI (7 metod, role, sygnatury),
- pułapka: nazwy klas/metod są kluczem → rename psuje deszyfrowanie,
- jak odtworzyć build (komendy, wersje, seed), jak zweryfikować (testy),
- ograniczenia i uwagi prawne: materiał edukacyjny, kod należy do autorów,
  nie publikuj cudzych bibliotek, nie obchodź licencji.

Wymagania: każda sekcja ma komendę lub plik, który to potwierdza; zero zdań
"powinno działać" bez dowodu.
Kryteria akceptacji: dokument wystarcza do odtworzenia builda od zera przez osobę
trzecią; linki do plików w repo działają.
```

---

## Zasady przekazywania kontekstu między promptami

Doklejaj do każdego kolejnego promptu krótki blok stanu (max 10 linii):

```
STAN PROJEKTU
- ukończone passy: <lista z numerami>
- pliki: <ścieżki>
- testy: <ile zielonych / co czerwone>
- decyzje: <np. seed=..., liczba tablic=..., wariant szyfru per klasa>
- następny krok: <numer promptu>
```

To trzyma model w ryzach i nie pozwala mu "przeprojektować" wcześniejszych warstw –
szczególnie rename (#6–7) i kolejności szyfrowania (#21–22), bo te dwa elementy
są w tym obfuskatorze nierozerwalne.

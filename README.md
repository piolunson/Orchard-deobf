# Orchard-deobf

Dekompilacja i deobfuskacja moda **Orchard Client 1.9.3+1.21.11** (Fabric, Minecraft 1.21.11).

Oryginalny plik: `downloads/original.jar` (dawniej `6b975fe5-43f6-4f29-b96e-d31ee08350c8.jar`).
Przebudowany (zdeobfuskowany) plik: `downloads/rebuilt.jar`.

## Struktura repozytorium

```
decompiled/   - źródła z dekompilatora (Vineflower), oryginalne nazwy klas
deobfed/      - źródła czytelne: nazwy klas/pakietów nadane od funkcji,
                przemianowane prywatne pola i metody + mapy zmian
downloads/    - original.jar (oryginał) i rebuilt.jar (wersja zdeobfuskowana)
native/       - 6 bibliotek natywnych wyciągniętych z r/qc6e0b050db66c8d9.dat
                (ELF/Mach-O/PE) + opis, co robią
strings/      - stringi odzyskane z pamięci + opis schematu szyfrowania
prompts/      - 48 promptów systemowych odtwarzających ten obfuskator krok po kroku
```

Do tego w `deobfed/`:
- `MAPPING.md` – tabela „obfuskowana klasa → nazwa opisowa”,
- `classmap.txt`, `membermap.txt` – pełne mapy zmian nazw,
- `Renamer.java.txt` – narzędzie (ASM) użyte do deobfuskacji.

## Co to za plik

| | |
|---|---|
| Mod id | `orchard` |
| Nazwa | Orchard Client (`1.21.11 Utility mod`) |
| Wersja | `1.9.3+1.21.11` |
| Loader | Fabric (`fabricloader 0.19.3 – 0.20.1`), `fabric-api` |
| Java | `>=21` (bytecode klasy 61 = Java 17) |
| Środowisko | `client` |
| Rozmiar | 25 klas, 770 005 B rozpakowane |

`fabric.mod.json` podaje klasę `q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00baa`
jako `LanguageAdapter` (i `Main-Class` w manifeście).

## Warstwy ochrony (ustalone w trakcie analizy)

1. **Obfuscator stringów + zaciemnianie przepływu sterowania.**
   Każda klasa ma tablice szyfrogramów (`String[]`, `int[]`, `long[]`) i prywatne funkcje
   deszyfrujące typu `String b(int, int)` / `int a(int, int)`. Ciała tych funkcji są
   „spłaszczone” (dziesiątki etykiet, `goto`, `tableswitch`, tabele pośrednie), przez co
   Vineflower nie dekompiluje 39 metod w 12 klasach – w źródłach są one zostawione jako
   komentarz z pełnym bajtkodem (`// $VF: Couldn't be decompiled`).
2. **JNIC – spakowane biblioteki natywne.**
   `r/qc6e0b050db66c8d9.idx` + `r/qc6e0b050db66c8d9.dat` to kontener z bibliotekami
   natywnymi dla 6 platform (offsety w `.idx`):

   ```
   WINDOWS_X86_64    0       199680
   WINDOWS_AARCH64   199680  397312
   MACOS_X86_64      397312  557907
   MACOS_AARCH64     557907  772323
   LINUX_X86_64      772323  925403
   LINUX_AARCH64     925403  1112587
   ```

   Klasa `...cf00.q0dfd066b0` (w `deobfed/` jako `util/lzma/LzmaInputStream`) ma statyczny
   blok, który wybiera platformę (`os.name` / `os.arch`), czyta `layout.txt`-owy indeks,
   wycina odpowiedni fragment `.dat`, dekompresuje go strumieniem LZMA-chunków
   (`deobfed/util/lzma/*` – pełny dekoder LZMA: `RangeDecoder`, `LzmaDecoder`,
   `LenDecoder`, `OutWindow`, …), zapisuje do pliku tymczasowego i robi `System.load(...)`.
3. **Natywne funkcje deszyfrujące / „most” JNI.**
   Klasa `...cf00a` zawiera `private static native` metody (`a(int,int)`, `aa(int,long)`,
   `aaa(int,int,char)`, `b(int,int)`, `bb(int,long)`, `q0dfd066bL()`, `ab(Path)`) – to one
   dostarczają część odszyfrowanych stringów i logikę startową po stronie natywnej.

### Ważne odkrycie: nazwy klas są kluczem szyfru

W kodzie deszyfrującym odczytywany jest stos wywołań i hash nazwy klasy:

```java
StackTraceElement[] st = new Throwable().getStackTrace();
...
int h = st[i].getClassName().hashCode();
```

Dlatego **nie można zmienić nazw klas w działającym jarze** – po zmianie nazwy deszyfrowanie
zwraca śmieci (`StringIndexOutOfBoundsException` w `<clinit>`). Zostało to sprawdzone
eksperymentalnie: po przemianowaniu klas wszystkie 24 klasy „logiczne” padały przy
inicjalizacji, po pozostawieniu nazw – zero błędów.

Konsekwencja dla repozytorium:

- `deobfed/` to **czytelny widok** (nazwy klas/pakietów od funkcji) – do analizy, nie do
  uruchamiania,
- `downloads/rebuilt.jar` zachowuje **oryginalne nazwy klas** (inaczej nie działa), ale ma
  przemianowane prywatne pola i metody (111 pól, 62 metod) oraz czytelne nazwy w źródłach.

### Inne znaleziska

- `r/f8.bin` (plaintext): `{"schema":1,"apiBase":"https://auth.blissffa.net"}` – endpoint
  autoryzacji klienta.
- `680e99c8-5308-4ae7-a66e-b00ad6628b8b.bin` – 816 bajtów hex (hash/licencja).
- `assets/m2c8/textures/w6t2c8/p8m4c2n7v6x1.png` + `.mcmeta` – animowana ikona moda.
- Mod to w praktyce **loader/bootstrap**: klasy to wrapperki Fabrica
  (`LanguageAdapter`, `ModContainerImpl`, `InvocationHandler` dla `LoaderModMetadata`)
  plus instalator natywek; właściwa logika klienta siedzi w bibliotekach natywnych.

## Jak powstały pliki

1. `unzip original.jar` – 25 klas + zasoby.
2. **Dekompilacja:** Vineflower 1.10.1 (`-dgs=1 -hdc=0 -rsy=1 --epl=1`) na JDK 21 →
   `decompiled/` (97 255 linii, 25 plików).
3. **Deobfuskacja (ASM 9.7.1):**
   - analiza ról klas (interfejsy, wywołania Fabrica, zasoby) → nazwy opisowe,
   - mapowanie surowego bajtkodu (`ClassRemapper` + `SimpleRemapper`): klasy/pakiety,
   - przemianowanie prywatnych pól (`field_N`) i prywatnych metod statycznych
     (`decryptString_N`, `decryptInt_N`, `helper_N`) – z pominięciem metod `native`
     i metod nadpisujących API (żeby nie zepsuć override/JNI),
   - ponowna dekompilacja przemianowanego bajtkodu → `deobfed/`.
4. **Rebuild:** ten sam przebieg z zachowaniem nazw klas → `downloads/rebuilt.jar`
   (klasy + `fabric.mod.json` + `assets/` + `r/` + manifest).

Pełny skrypt/narzędzie: `deobfed/Renamer.java.txt` (wymaga `asm`, `asm-tree`, `asm-commons`).

## Weryfikacja

- `rebuilt.jar`: strukturą identyczny z oryginałem (25 klas, te same zasoby, ten sam
  `fabric.mod.json` i `Main-Class`).
- Test inicjalizacji: wszystkie 25 klas z `rebuilt.jar` ładuje się bez błędu – identycznie
  jak oryginał (klasa `LzmaInputStream` wycina natywkę dla `linux/amd64` z `r/*.dat` i robi
  `System.load`, więc test obejmuje też ścieżkę natywną).
- **Czego nie sprawdzono:** uruchomienia w Minecrafcie 1.21.11 (brak klienta gry w tym
  środowisku) – nie ma więc testu „w grze”.

## Ograniczenia

- Stringi w kodzie pozostają zaszyfrowane: deszyfrowanie wymaga klucza zależnego od miejsca
  wywołania i nazwy klasy, a część funkcji deszyfrujących jest `native`.
- 39 metod (głównie `<clinit>` i funkcje deszyfrujące) Vineflower zostawił jako bajtkod w
  komentarzu – to efekt zaciemnienia przepływu sterowania, nie błąd eksportu.
- `deobfed/` (nazwy klas zmienione) **nie jest** wersją do uruchamiania – patrz wyżej.

## Uwagi prawne

Materiał edukacyjny (analiza obfuskacji, RE). Kod i zasoby należą do ich autorów;
repozytorium nie jest powiązane z autorem Orchard Client.

## Natywki (`native/`)

`r/qc6e0b050db66c8d9.dat` to nie jeden plik, a **strumień LZMA2** (158 490 B → 1 112 587 B),
z którego `r/qc6e0b050db66c8d9.idx` wycina sześć bibliotek: Windows x64/ARM64 (PE32+),
macOS x64/ARM64 (Mach-O), Linux x64/ARM64 (ELF PIE, stripped). Wyciągnięte kodem samego
moda (klasa `q0dfd066b0` jako `InputStream`) – leżą w `native/`, opis w `native/README.md`.

Biblioteka eksportuje **jeden** symbol – `Java_..._cf00a_q0dfd066bL` – 29-bajtowy stub,
który woła `JNIEnv->RegisterNatives` z 7 metodami z `.data`:

| metoda | rola |
|---|---|
| `a(II)I`, `aa(IJ)J`, `ba(IJ)I`, `bb(IJ)I` | zaciemniona arytmetyka (mirror funkcji javowych, m.in. w `...cf00bab`) |
| `aaa(IIC)String`, `b(II)String` | deszyfratory stringów – klucz z `getStackTrace()[1]` (klasa + metoda wywołująca) |
| `ab(Path)V` | otwiera własny JAR jako `ZipFile` i chodzi po wpisach (`entries`, `getSize`, `endsWith`) |

W natywkach **nie ma** żadnych wywołań sieciowych ani `exec`/`dlopen` – cały ruch
(np. `https://auth.blissffa.net`) jest w Javie.

## Stringi (`strings/`)

Schemat: szyfrogramy w `static final String[]`, deszyfrują 62 metody javowe + 2 natywki,
a klucz to `(hashCode(klasa) ^ hashCode(metoda)) >> 16 ^ stała` **wywołującego** –
dlatego zmiana nazw klas/metod psuje deszyfrowanie (patrz wyżej).

Udało się odzyskać 22 stringi, które mod odszyfrował już w `<clinit>` – m.in. endpoint
`/api/free/v1/client/`, znacznik `.v1s0r`, wzorce `[a-f0-9]{64}`,
`"payload"\s*:\s*"..."`, ścieżkę pliku licencji na macOS i listę `getAuthors…getVersion`.
Pełna lista i opis ograniczeń: `strings/README.md`, `strings/recovered_strings.txt`.

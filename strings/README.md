# Stringi: co udało się odszyfrować

## Jak działa szyfrowanie

1. Każda klasa trzyma **tablice szyfrogramów** jako `static final String[]`
   (np. `...cf00aab.baa` – 42 wpisy, `...cf00b.b` – 25 wpisów, `...cf00baa.a` – 23 wpisy).
   W klasach są też duże wpisy 2 000–2 900 znaków: to **pakiety** wielu stringów
   (każdy poprzedzony znakiem-długością), rozpakowywane w `<clinit>`.
2. Deszyfruje **62 metody** `private static String ...(int, int[, char])` (po jednej
   na klasę/„szablon”) oraz **dwie natywki** (`aaa(IIC)`, `b(II)`) – patrz `native/README.md`.
3. Klucz jest liczony **z miejsca wywołania**:

   ```java
   StackTraceElement e = new Throwable().getStackTrace()[1];   // bezpośredni wywołujący
   int k = (e.getClassName().hashCode() ^ e.getMethodName().hashCode()) >> 16 ^ STALA;
   for (int i = 0; i < c.length; i++) c[i] ^= TAB[i & 31] ^ k;  // + łańcuch add/sub
   ```

   Czyli szyfrogram jest przypisany do **konkretnej pary (klasa, metoda)**. Zmiana nazwy
   klasy lub metody (albo wywołanie deszyfratora z innego miejsca) daje śmieci –
   to ta sama pułapka, która uniemożliwia „przemianowanie i uruchomienie” (opisana
   w głównym README).
4. Deszyfratory **cache'ują** wynik w tablicach `Object[]`/`StackTraceElement[][]`
   po indeksie, więc pierwsze wywołanie dla danego indeksu ustala klucz na stałe.
5. Indeksy liczone są przez dodatkowe „junk” funkcje (`ba(...)`, `ab(...)`, `a(...)`,
   natywne odpowiedniki) i sprawdzenia anty-tamper z `throw null`, więc samo
   podstawienie argumentów nie wystarcza.

## Co udało się odzyskać

Wczytanie klas (z `r/` na classpath, więc natywki też się ładują) i odczyt tablic
**po ich inicjalizacji** daje stringi, które mod zdążył odszyfrować w `<clinit>` –
są tam już jawnym tekstem. Pełna lista: `recovered_strings.txt` (22 wpisy), m.in.:

```
/api/free/v1/client/
.v1s0r
[a-f0-9]{64}
"payload"\s*:\s*"([A-Za-z0-9+/_=-]+)"
"id"\s*:\s*"orchard"
"edition"\s*:\s*"([^"]*)"
(?:/private)?/var/(?:mobile/Containers/Data|containers/Bundle)/Application/[0-9A-Fa-f]{8}(?:-[0-9A-Fa-f]{4}){3}-[0-9A-Fa-f]{12}(?:/.*)?
[0-9A-Za-z][0-9A-Za-z._+-]{0,31}
getAuthors getContact getContributors getCustomElement getCustomValue(s)
getDescription getIconPath getId getLicense getName getVersion
containsCustomElement containsCustomValue
```

Te stringi pasują do warstwy licencyjnej/auth: endpoint `/api/free/v1/client/`,
`.v1s0r`, heksowy token `[a-f0-9]{64}`, JSON z `payload`/`edition`/`id` oraz ścieżka
do pliku licencji w `Application Support`/`Containers` na macOS.

## Czego nie udało się odszyfrować w pełni i dlaczego

Pozostałe ~600 stringów (nazwy modułów GUI, opisy, komunikaty) leży w tablicach
zaszyfrowanych i wymaga **klucza właściwego dla miejsca wywołania**. Próby podjęte
w trakcie analizy:

* **brute-force 16-bitowego klucza na wyniku deszyfratora** – nie działa, bo klucz
  nie jest dokładany na końcu jako jednolity XOR (część szablonów wplata go przed
  łańcuchem `add/sub`, a część przez rotację), więc `wynik ^ X` nie daje tekstu;
* **wywołanie deszyfratora z 2 048 kolejnych argumentów** – trafia tylko wtedy, gdy
  indeks jest `arg ^ stala`; w większości metod indeks zależy też od „junk” funkcji
  i drugiego argumentu, a poza zakresem leci `ArrayIndexOutOfBoundsException`;
* **podstawienie własnych identyfikatorów wywołującego** (generowane klasy-stuby
  z nazwą oryginalnej klasy i metody, w osobnym classloaderze, przez ASM) – mechanizm
  działa (rama stosu się zgadza), ale bez **prawdziwych argumentów z miejsca wywołania**
  nie da się wybrać właściwego wpisu, a cache przypina klucz do indeksu;
* **poszerzenie tablic (Unsafe, 65 536 kopii wpisu)** – usuwa `AIOOBE`, ale nie problem
  klucza.

Wniosek: pełne odszyfrowanie wymaga albo **uruchomienia moda w kliencie Fabric/Minecraft
1.21.11** i podejrzenia stringów w locie (np. agent `-javaagent` z hookiem na
`String.intern`/`ldc`), albo dalszego, ręcznego reversalowania 62 deszyfratorów –
to już nie jest deobfuskacja, a rozbiór kryptografii obfuscatora.

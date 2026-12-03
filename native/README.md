# Natywne biblioteki z `r/qc6e0b050db66c8d9.dat`

Ten katalog zawiera **wszystkie sześć** bibliotek natywnych wyciągniętych z moda.
Nie są one osobnymi plikami w JAR-ze – siedzą w jednym pojemniku `r/qc6e0b050db66c8d9.dat`
i są wybierane w czasie działania programu.

## 1. Jak są zapakowane

`r/qc6e0b050db66c8d9.dat` ma 158 490 B, ale offsety w `r/qc6e0b050db66c8d9.idx` sięgają
1 112 587 – bo `.dat` to **strumień LZMA2 (kontener XZ)**, a offsety dotyczą strumienia
*po dekompresji*. Dekoduje go własna klasa `...cf00.q0dfd066b0` (dziedziczy `InputStream`,
czyta nagłówki bloków, zakres, właściwości LZMA). Po dekompresji: **1 112 587 B**.

| platforma | offset | rozmiar | format (z `file`) |
|---|---:|---:|---|
| WINDOWS_X86_64 | 0 | 199 680 | PE32+ DLL, x86-64 |
| WINDOWS_AARCH64 | 199 680 | 197 632 | PE32+ DLL, Aarch64 |
| MACOS_X86_64 | 397 312 | 160 595 | Mach-O 64-bit x86_64 dylib |
| MACOS_AARCH64 | 557 907 | 214 416 | Mach-O 64-bit arm64 dylib |
| LINUX_X86_64 | 772 323 | 153 080 | ELF 64-bit x86-64, PIE, stripped |
| LINUX_AARCH64 | 925 403 | 187 184 | ELF 64-bit aarch64, PIE, stripped |

|<br>
**Jak mod je ładuje** (`<clinit>` klasy `q0dfd066b0`):
1. `os.name` + `os.arch` → klucz platformy (`platformKey`),
2. `readLayout` czyta `/r/qc6e0b050db66c8d9.idx` (`getResourceAsStream`),
3. strumień LZMA jest przeskakiwany do `[start, end)`,
4. segment trafia do pliku tymczasowego `nrt*.tmp` (`deleteOnExit`),
5. `System.load(...)`.

Gdy w JAR-ze brakuje `r/`, leci `UnsatisfiedLinkError("Unsupported native platform: ...")`.

## 2. Co biblioteka eksportuje

W `LINUX_X86_64.so` jest **dokładnie jeden** symbol dynamiczny:

```
Java_..._cf00a_q0dfd066bL   (FUNC, GLOBAL, 29 bajtów, offset 0x2174)
```

To nie jest implementacja – to 29-bajtowy stub, który robi:

```asm
mov rax, [rdi]          ; JNIEnv*
mov rax, [rax+0x6b8]    ; JNIEnv->RegisterNatives (slot 215)
lea rdx, [0x280e0]      ; tablica JNINativeMethod w .data
mov ecx, 7              ; nMethods
jmp rax                 ; RegisterNatives(env, clazz, methods, 7)
```

Tablica w `.data` (adresy rozwiązywane relokacjami `R_X86_64_RELATIVE`) rejestruje
7 metod zadeklarowanych w `...cf00a` jako `native`:

| # | metoda (Java) | adres w .text |
|---|---|---:|
| 0 | `a(II)I` | 0x2191 |
| 1 | `aa(IJ)J` | 0x2577 |
| 2 | `aaa(IIC)String` | 0x2ce8 |
| 3 | `ab(Path)V` | 0x3af8 |
| 4 | `ba(IJ)I` | 0xc7e0 |
| 5 | `b(II)String` | 0xcf84 |
| 6 | `bb(IJ)I` | 0x25401 |

Reszta `.text` (147 KB) to te siedem funkcji plus wygenerowany „szum” (mirror kodu
Java, martwe gałęzie, sprawdzenia `ExceptionCheck` po każdym wywołaniu JNI).

## 3. Co te funkcje robią

Referencje JNI zaszyte w bibliotece (`strings -a`) są tu najważniejszą poszlaką:
`java/lang/String`, `toCharArray`, `intern`, `java/lang/Throwable`, `getStackTrace`,
`getClassName`, `getMethodName`, `hashCode`, `java/util/zip/ZipFile`, `getEntry`,
`getSize`, `entries`, `nextElement`, `isDirectory`, `endsWith`, `java/nio/file/Path`,
`toFile`, oraz nazwy własnych klas moda (`...cf00a`, `...cf00aba`, `...cf00bab`)
i sygnatury `[Ljava/lang/String;`, `(IIC)Ljava/lang/String;`, `(II)Ljava/lang/String;`,
`()[Ljava/lang/StackTraceElement;`.

* **`a`, `aa`, `ba`, `bb` – arytmetyka „opaque”.** To nie kryptografia, tylko
  zaciemnione odpowiedniki funkcji czysto całkowitych używanych do liczenia indeksów
  w `<clinit>` i w deszyfratorach. Dla porównania `...cf00bab` zawiera **jawne
  odpowiedniki w Javie**, np. `int a(int x,int y) { int v = ba[x ^ -1616862587] ^ y ^ x; v -= 28493; ... return v; }`
  – czyli natywka liczy to samo, co widoczny kod, tylko „nieczytelnie”.
* **`aaa(IIC)String` i `b(II)String` – deszyfratory stringów.** Kod robi:
  `FindClass("...cf00a")` → `GetStaticFieldID(..., "[Ljava/lang/String;")` →
  `GetStaticObjectField` → `GetObjectArrayElement(tablica, indeks)` (dla `aaa`
  indeks = `arg2 ^ 0x1d89`), potem `Throwable.getStackTrace()` →
  `getClassName()`/`getMethodName()`/`hashCode()`, XOR tablicy znaków i `intern()`.
  Czyli **klucz zależy od klasy i metody wywołującej** – dokładnie jak w deszyfratorach
  javowych (`var6 = st[1]; (st[1].getClassName().hashCode() ^ st[1].getMethodName().hashCode()) >> 16 ^ stała`).
* **`ab(Path)V`** – jedyna funkcja „środowiskowa”: dostaje `Path` (czyli własny JAR moda),
  otwiera go jako `ZipFile` i chodzi po wpisach (`entries`/`nextElement`/`isDirectory`/
  `getSize`/`endsWith`). To pomocnik sprawdzający zawartość archiwum (integralność /
  lokalizowanie zasobów), wołany z `...cf00bb.ab(Path)`.

### Czego w natywkach **nie ma**

Sprawdzone w tablicy symboli/łańcuchach wszystkich sześciu plików: brak
`connect`, `send`, `recv`, `socket`, `getaddrinfo`, `exec`, `fork`, `dlopen`, `system`.
Natywki nie mają własnej komunikacji sieciowej ani nie uruchamiają procesów –
cały ruch sieciowy (np. `https://auth.blissffa.net`) jest w kodzie Javy.

## 4. Hashe (SHA-256)

```
5273da94d4d5fdd4c7d955453d78100a7280a954595ecbdf36c8904b3caa0504  LINUX_X86_64.so
610118baecb74ec6e9dc4534cd05d4fbcc8cf83a4ca19141742191247697ae8b  LINUX_AARCH64.so
d9d32cb70809351641e81d9606c436cfda5ef83581b989f001806b4413aa0cce  WINDOWS_X86_64.so
e24ee7f977eca3600cff17c9b30059e39ebe3e993b196e93393c8c48e02954e0  WINDOWS_AARCH64.so
6fcef997ea70143ec4e9fd40b09153b3a8d4e9e47de449f5ccfa5f188a9beda8  MACOS_X86_64.so
14a70a9599f92cbcca1aba7534cb2513e8991579db01e0768d6312eb0ff5bbcd  MACOS_AARCH64.so
```

## 5. Jak odtworzyć

Segmenty wyciągnięto **kodem samego moda** (nie zgadywaniem formatu): klasa
`q0dfd066b0` z `original.jar` została użyta jako `InputStream`, wynik podzielono
offsetami z `.idx`. Odtworzenie:

```java
InputStream dec = new q0dfd066b0(Files.newInputStream(datPath));  // LZMA2 -> 1 112 587 B
```

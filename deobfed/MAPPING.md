# Mapa deobfuskacji

Projekt: **Orchard Client 1.9.3+1.21.11** (Fabric).
Narzędzie: ASM 9.7.1 `ClassRemapper` + `SimpleRemapper` (patrz `Renamer.java.txt`).

## Klasy

Oryginalne nazwy są w paczkach `q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650`
oraz `...q9c1016a7aaf841d094528452b411cf00`.

| Oryginał | Nazwa opisowa | Rola |
|---|---|---|
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aa` | `orchard/deobf/util/CryptoHelpers` | pomocnicze funkcje deszyfrujące (int → int, String) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aaa` | `orchard/deobf/loader/ModRegistrar` | rejestracja/uzupełnianie modów w Fabric Loaderze |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aab` | `orchard/deobf/loader/ModContainerPatcher` | patchowanie `ModContainerImpl` (mapy, zależności, wyjątki) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00ab` | `orchard/deobf/loader/ModMetadataProxy` | `InvocationHandler` proxy dla `LoaderModMetadata` |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00aba` | `orchard/deobf/util/ArchiveUtils` | operacje na ZIP / archiwach (odczyt wpisów, rozpakowanie) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00abb` | `orchard/deobf/util/StringCipher` | szyfrowanie/deszyfrowanie stringów |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00b` | `orchard/deobf/launch/LaunchChecks` | sprawdzanie właściwości startowych (`Properties`, `Map`) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00ba` | `orchard/deobf/loader/PatchedModContainer` | wrapper `ModContainerImpl` (`findPath`, `getOrigin`) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00baa` | `orchard/deobf/OrchardLanguageAdapter` | `LanguageAdapter` + `main` (punkt wejścia jara) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00bb` | `orchard/deobf/native/NativeLibraryInstaller` | instalator bibliotek natywnych (blokady plików, rozpakowanie) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b0` | `orchard/deobf/util/lzma/LzmaInputStream` | strumień LZMA-chunków + wybór i `System.load` natywki |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b1` | `orchard/deobf/util/lzma/Subcoder` | podkoder literałów |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b2` | `orchard/deobf/util/lzma/RangeDecoder` | dekoder zakresowy (z bufora) |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b3` | `orchard/deobf/util/lzma/LiteralDecoder` | dekoder literałów |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b4` | `orchard/deobf/util/lzma/LiteralDecoderBase` | baza dekodera literałów |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b5` | `orchard/deobf/util/lzma/LenDecoder` | dekoder długości dopasowań |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b6` | `orchard/deobf/util/lzma/LenDecoderBase` | baza dekodera długości |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b7` | `orchard/deobf/util/lzma/SubcoderState` | tablice prawdopodobieństw podkodera |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b8` | `orchard/deobf/util/lzma/OutWindow` | okno wyjściowe / słownik |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b9` | `orchard/deobf/util/lzma/LzmaDecoder` | główny dekoder LZMA |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b10` | `orchard/deobf/util/lzma/LzmaDecoderBase` | baza stanu dekodera LZMA |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b11` | `orchard/deobf/util/lzma/LzmaState` | stan dekodera |
| `q527e81cf23434ca6b9fac2a342d96ed9/qee5355f8485b42b29ed87bc9e7ba8650/q9c1016a7aaf841d094528452b411cf00/q0dfd066b12` | `orchard/deobf/util/lzma/RangeDecoderBase` | baza dekodera zakresowego |

## Klasy pozostawione bez zmian (wiążą się z JNI / natywkami)

| Klasa | Rola | Dlaczego bez zmian |
|---|---|---|
| `q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00a` | most JNI (`private static native ...`) | nazwa klasy i nazwy metod `native` są wiązane przez bibliotekę natywną (`RegisterNatives` / `FindClass`) |
| `...q9c1016a7aaf841d094528452b411cf00bab` | wyjątek rzucany także z kodu natywnego | może być tworzony po stronie natywnej (`FindClass`) |

## Pola i metody

`membermap.txt` zawiera pełną listę (173 pozycje):

- prywatne pola → `field_1`, `field_2`, … (111 zmian),
- prywatne metody statyczne → `decryptString_N` (zwracające `String`), `decryptInt_N`
  (zwracające `int`/`long`), `helper_N` (pozostałe) – 62 zmiany.

Nie zmieniano: metod `native`, konstruktorów, metod publicznych/pakietowych oraz metod
nadpisujących API Fabrica/JDK (`create`, `invoke`, `findPath`, `getOrigin`, `read`, `skip`, …).

## Dlaczego `deobfed/` nie jest wersją do uruchamiania

Funkcje deszyfrujące liczą klucz z nazwy klasy wywołującego:

```java
StackTraceElement[] st = new Throwable().getStackTrace();
int h = st[i].getClassName().hashCode();
```

Po zmianie nazwy klasy odszyfrowanie zwraca śmieci (sprawdzone – `StringIndexOutOfBoundsException`
w `<clinit>`). Dlatego `downloads/rebuilt.jar` ma oryginalne nazwy klas, a `deobfed/`
jest widokiem do czytania.

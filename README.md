# Glass Visuals 0.1.0 — źródła moda

Pierwszy etap: klient Fabric 1.21.11. To nie jest komplet wszystkich planowanych modułów.

## W kodzie
- Right Shift: menu z kategoriami Interface, HUD, Settings.
- Pięć motywów tła menu bez obrazków; wybór zmienia też kolor akcentu.
- HUD: watermark, FPS, współrzędne, przełączniki i pozycja.
- Krótka animacja rozpadających się pikselowych odłamków po zamknięciu menu (nie pełny shader szkła).
- Zapis ustawień do config/glassvisuals.properties i reset.

## Budowanie
Wymagane: JDK 21, Gradle 9.2.1 (lub zgodna wersja Gradle 9), internet.
W katalogu projektu uruchom `gradle build`. Wynik powinien znaleźć się w `build/libs/` (plik glassvisuals-0.1.0.jar, nie sources).
Skopiuj wynikowy JAR i Fabric API dla 1.21.11 do katalogu mods profilu Fabric 1.21.11 z Loader 0.18.4 lub nowszym.
Projekt nie zawiera wrappera Gradle ani binarnego JAR. Nie został skompilowany ani uruchomiony w tej sesji (brak dostępu do repozytoriów Gradle).

## Sterowanie
Right Shift otwiera menu. Esc lub x zamyka. W HUD przeciągnięcie paska przesuwa HUD względem ekranu (pozycja zapisywana po przeciąganiu).

## Kolejne etapy — jeszcze niezaimplementowane
Custom Hands, Hands Shader, Two Hand Hold, FreeLook, pozy trzecioosobowe, Player Preview, Local Skin, maska nurka z rurką, płetwy, Korblox Leg, NameProtect, Aspect Ratio / rozdzielczość, Glass Water, shadery, emotes, kill effects (Tung Tung Sahur, UFO, T-Rex itd.).
Nie ma atrap przełączników tych modułów w obecnej wersji.

## Zależności
Fabric Loom 1.14-SNAPSHOT, Yarn 1.21.11+build.4, Fabric Loader 0.18.4, Fabric API 0.141.1+1.21.11.

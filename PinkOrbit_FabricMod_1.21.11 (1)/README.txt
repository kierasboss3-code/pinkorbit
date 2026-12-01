Pink Orbit - mod Fabric na Minecraft 1.21.11 (tylko klient)

BUDOWANIE (potrzebny JDK 21):
1. Pobierz szablon z https://fabricmc.net/develop/template/ (1.21.11) - ma gradle wrapper.
2. Podmień w nim folder src/ na ten z tego zipa oraz fabric.mod.json.
3. Uruchom: ./gradlew build   (Windows: gradlew.bat build)
4. Gotowy plik .jar jest w build/libs/ - wrzuć do folderu mods (wymaga Fabric Loader + Fabric API).

Ustawienia (kolory, liczba pierścieni, prędkość) są na górze PinkOrbitClient.java.

BUDOWANIE NA GITHUBIE (bez instalowania Javy):
1. Załóż darmowe konto na github.com, utwórz nowe repozytorium.
2. Wgraj do niego całą zawartość tego zipa (Add file -> Upload files).
   Jeśli folder .github się nie wgra, utwórz plik .github/workflows/build.yml ręcznie (Add file -> Create new file).
3. Wejdź w zakładkę Actions -> "build" -> Run workflow.
4. Po ok. 3 minutach otwórz ukończone uruchomienie i pobierz "pinkorbit-jar" (Artifacts). W środku jest .jar do folderu mods.

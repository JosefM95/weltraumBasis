# weltraumBasis

Java-GLOOP-Projekt mit Java 17 und GLOOP 4.5 für Windows.

## Voraussetzungen

- Windows 10/11
- Eclipse Temurin JDK 21
- VS-Code Java Extension Pack

## Start

1. Projekt in VS-Code öffnen.
2. `src/Main.java` öffnen.
3. Mit `F5` die Konfiguration **Weltraum demo starten** ausführen.

Alternativ über die Kommandozeile:

```powershell
javac -encoding UTF-8 -cp "GLOOP_4.5_Windows\lib\GLOOP.jar;GLOOP_4.5_Windows\lib\jogl-all.jar;GLOOP_4.5_Windows\lib\gluegen-rt.jar;GLOOP_4.5_Windows\lib\jogl-all-natives-windows-amd64.jar;GLOOP_4.5_Windows\lib\gluegen-rt-natives-windows-amd64.jar" -d bin src\Main.java

java -cp "bin;GLOOP_4.5_Windows\lib\GLOOP.jar;GLOOP_4.5_Windows\lib\jogl-all.jar;GLOOP_4.5_Windows\lib\gluegen-rt.jar;GLOOP_4.5_Windows\lib\jogl-all-natives-windows-amd64.jar;GLOOP_4.5_Windows\lib\gluegen-rt-natives-windows-amd64.jar" Main
```

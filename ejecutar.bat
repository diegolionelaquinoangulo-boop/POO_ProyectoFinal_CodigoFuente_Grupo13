@echo off
rem Compila y ejecuta sin NetBeans (requiere JDK 17 o superior).
if not exist build\classes mkdir build\classes
dir /s /b src\*.java > fuentes.txt
javac -encoding UTF-8 -d build\classes @fuentes.txt
xcopy /E /I /Y src\imagenes build\classes\imagenes >nul
del fuentes.txt
java -cp build\classes gui.frmLogin

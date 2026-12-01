#!/bin/sh
# Compila y ejecuta sin NetBeans (requiere JDK 17 o superior).
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes $(find src -name "*.java") && cp -r src/imagenes build/classes/ && java -cp build/classes gui.frmLogin

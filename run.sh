#!/bin/bash
# Compile and run JeuStateProject (JavaFX) - macOS/Linux

JAVAFX_PATH="C:\Users\malek\Downloads\openjfx-lib\javafx-sdk-25.0.1\lib"

echo "Compilation et lancement du projet JeuStateProject (JavaFX)"
echo "=========================================================="

mkdir -p out
javac --module-path "$JAVAFX_PATH" --add-modules javafx.controls -cp "libs/*" -d out *.java

if [ $? -ne 0 ]; then
    echo "Erreur de compilation !"
    exit 1
fi

echo "Compilation reussie !"
echo "Lancement de GameApp (JavaFX)..."
java --module-path "$JAVAFX_PATH" --add-modules javafx.controls -cp "out:libs/*" GameApp

@echo off
setlocal enabledelayedexpansion

echo Compilation et lancement du projet JeuStateProject (JavaFX)
echo ============================================================

set JAVAFX_PATH=C:\Users\malek\Downloads\openjfx-lib\javafx-sdk-25.0.1\lib

echo Compilation...
mkdir out
javac --module-path "%JAVAFX_PATH%" --add-modules javafx.controls -cp "libs\*" -d out *.java

if %ERRORLEVEL% neq 0 (
    echo Erreur de compilation !
    pause
    exit /b 1
)

echo Compilation reussie !
echo Lancement de GameApp (JavaFX)...
java --module-path "%JAVAFX_PATH%" --add-modules javafx.controls -cp "out;libs\*" GameApp

pause

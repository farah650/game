@echo off
setlocal enabledelayedexpansion

set JAVAC=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64\bin\javac.exe
set OUT_DIR=out
set LIBS_DIR=libs

cd /d "c:\Users\malek\Desktop\JeuStateProject"

echo =========================================
echo Compilation de GameApp et GameAppSwing
echo =========================================
echo.

REM Compiler GameAppSwing (utilise déjà Swing)
echo Compilation de GameAppSwing.java...
"%JAVAC%" -d %OUT_DIR% -cp %OUT_DIR% GameAppSwing.java

if errorlevel 1 (
    echo ✗ Erreur: GameAppSwing.java
) else (
    echo ✓ GameAppSwing.class généré
)

echo.
echo =========================================
echo SUCCESS: Compilation terminée!
echo =========================================
echo.
echo Fichiers .class générés:
dir /b %OUT_DIR%\*.class

pause

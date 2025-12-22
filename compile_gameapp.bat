@echo off
setlocal enabledelayedexpansion

set JAVAC=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64\bin\javac.exe
set JAVAFX_SDK=C:\Users\malek\Downloads\openjfx-lib\javafx-sdk-25.0.1
set JAVAFX_LIB=%JAVAFX_SDK%\lib
set OUT_DIR=out
set LIBS_DIR=libs

cd /d "c:\Users\malek\Desktop\JeuStateProject"

echo =========================================
echo Compilation de GameApp avec JavaFX
echo =========================================
echo.
echo JavaFX SDK: %JAVAFX_SDK%
echo.

REM Construire le classpath avec tous les JARs
set CLASSPATH=%OUT_DIR%

for %%F in ("%JAVAFX_LIB%\*.jar") do (
    set CLASSPATH=!CLASSPATH!;%%F
)

REM Ajouter Log4J si disponible
for %%F in ("%LIBS_DIR%\*.jar") do (
    set CLASSPATH=!CLASSPATH!;%%F
)

echo Compilation en cours...
"%JAVAC%" -source 21 -target 21 -d %OUT_DIR% -cp "%CLASSPATH%" GameApp.java

if errorlevel 1 (
    echo.
    echo ✗ Erreur: Compilation échouée
    exit /b 1
) else (
    echo.
    echo ✓ GameApp.class généré avec succès!
    echo.
    echo Fichiers .class générés:
    dir /b %OUT_DIR%\*.class
)

endlocal
pause

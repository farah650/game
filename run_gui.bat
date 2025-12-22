@echo off
REM Script pour lancer GameAppSwing

set JAVA=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64\bin\java.exe
set PROJECT_DIR=c:\Users\malek\Desktop\JeuStateProject

cd /d "%PROJECT_DIR%"

echo =========================================
echo Lancement de GameAppSwing
echo =========================================
echo.
echo Application en cours de démarrage...
echo.

"%JAVA%" -cp out GameAppSwing

pause

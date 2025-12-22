@echo off
REM Script pour lancer Main (test console)

set JAVA=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64\bin\java.exe
set PROJECT_DIR=c:\Users\malek\Desktop\JeuStateProject

cd /d "%PROJECT_DIR%"

echo =========================================
echo Test du State Pattern - Classe Main
echo =========================================
echo.

"%JAVA%" -cp out Main

echo.
pause

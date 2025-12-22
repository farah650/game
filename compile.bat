@echo off
setlocal enabledelayedexpansion

cd /d "c:\Users\malek\Desktop\JeuStateProject"

set JAVAC=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64\bin\javac.exe

if not exist out mkdir out

echo Compilation en cours...
!JAVAC! -d out *.java

if errorlevel 1 (
    echo Erreur de compilation
    exit /b 1
) else (
    echo Compilation reussie
    dir /b out
)

endlocal

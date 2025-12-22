@echo off
REM Définir le chemin de javac
set JAVAC=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64\bin\javac.exe
set JAVA=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64\bin\java.exe

REM Aller au répertoire du projet
cd /d "c:\Users\malek\Desktop\JeuStateProject"

REM Créer le répertoire de sortie s'il n'existe pas
if not exist out mkdir out

REM Nettoyer les anciens fichiers .class
del /Q out\*.class 2>nul

echo =========================================
echo Compilation des fichiers Java
echo =========================================

REM Compiler les fichiers Java (sans GameApp et GameAppSwing qui dépendent de JavaFX)
"%JAVAC%" -d out ^
    GameState.java ^
    PlayerState.java ^
    GameContext.java ^
    PlayerContext.java ^
    MenuState.java ^
    PlayingState.java ^
    PausedState.java ^
    GameOverState.java ^
    IdleState.java ^
    RunningState.java ^
    JumpingState.java ^
    DyingState.java ^
    Main.java

if errorlevel 1 (
    echo.
    echo ERREUR: La compilation a échoué
    exit /b 1
) else (
    echo.
    echo SUCCESS: Compilation terminée
    echo.
    echo Fichiers .class générés:
    dir /b out\*.class
)

endlocal
pause

@echo off
setlocal enabledelayedexpansion

REM Définir les chemins
set JAVA_HOME=C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64
set PROJECT_DIR=c:\Users\malek\Desktop\JeuStateProject
set JAVAC=%JAVA_HOME%\bin\javac.exe
set JAVA=%JAVA_HOME%\bin\java.exe

cd /d "%PROJECT_DIR%"

echo =========================================
echo Configuration et compilation avec Gradle
echo =========================================
echo.

REM Créer le répertoire de sortie
if not exist out mkdir out
del /Q out\*.class 2>nul

REM Essayer d'utiliser gradlew
echo Tentative de compilation avec Gradle...
set PATH=%JAVA_HOME%\bin;%PATH%

REM Afficher les versions
echo Java version:
"%JAVA%" -version 2>&1
echo.
echo Javac version:
"%JAVAC%" -version 2>&1
echo.

REM Télécharger les dépendances avec Maven au lieu de Gradle
echo Création d'un répertoire pour les dépendances...
if not exist libs mkdir libs

echo.
echo Téléchargement des dépendances JavaFX et Log4J...
REM Nous allons télécharger les dépendances nécessaires

REM Pour maintenant, compilons sans JavaFX/Log4J et créons des versions simplifiées

REM Compiler les fichiers qui ne dépendent pas de JavaFX
echo.
echo Compilation des fichiers Java...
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
    echo Erreur: Compilation des classes de base échouée
    exit /b 1
)

echo.
echo SUCCESS: Compilation des fichiers de base terminée!
echo.
echo Classes compilées:
dir /b out\*.class

REM Maintenant essayons de compiler GameApp et GameAppSwing
echo.
echo =========================================
echo Tentative de compilation de GameApp et GameAppSwing...
echo =========================================

REM Pour cela, nous avons besoin de JavaFX
REM Cherchons les JARs JavaFX dans VS Code ou téléchargeons-les

REM Essayons avec Gradle
echo.
echo Utilisation de Gradle pour télécharger les dépendances...
if exist gradlew.bat (
    call gradlew.bat compileJava 2>&1 | findstr /R "BUILD|FAILURE|SUCCESS|:compileJava"
) else (
    echo Gradle wrapper non disponible
)

echo.
pause
endlocal

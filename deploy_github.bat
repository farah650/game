@echo off
REM Script pour déposer le projet sur GitHub

setlocal enabledelayedexpansion

cd /d "c:\Users\malek\Desktop\JeuStateProject"

echo =========================================
echo Déploiement sur GitHub
echo =========================================
echo.

REM Vérifier si git est installé
git --version >nul 2>&1
if errorlevel 1 (
    echo ERREUR: Git n'est pas installé
    echo Veuillez installer Git depuis: https://git-scm.com/download/win
    pause
    exit /b 1
)

echo [1/6] Initialisation du repository Git...
git init
if errorlevel 1 (
    echo ERREUR lors de git init
    pause
    exit /b 1
)
echo ✓ Repository initialisé

echo.
echo [2/6] Configuration Git (nom et email)...
git config user.name "Malek"
git config user.email "votre_email@example.com"
echo ✓ Configuration complètée

echo.
echo [3/6] Ajout de tous les fichiers...
git add .
echo ✓ Fichiers ajoutés

echo.
echo [4/6] Premier commit...
git commit -m "Initial commit: JeuStateProject - Design Pattern State en Java"
if errorlevel 1 (
    echo ERREUR: Les fichiers ne peuvent pas être commités
    pause
    exit /b 1
)
echo ✓ Commit créé

echo.
echo [5/6] Ajout du remote GitHub...
git remote add origin https://github.com/farah650/game.git
if errorlevel 1 (
    echo NOTE: Remote origine existe déjà
)
echo ✓ Remote configuré

echo.
echo [6/6] Push vers GitHub...
echo.
echo IMPORTANT: Vous allez être invité à entrer vos identifiants GitHub
echo Utilisez votre token d'accès personnel ou vos identifiants
echo.
git branch -M main
git push -u origin main

if errorlevel 1 (
    echo.
    echo ERREUR: Le push a échoué
    echo Vérifiez que:
    echo - Vous avez accès au repository: https://github.com/farah650/game
    echo - Vos identifiants GitHub sont corrects
    echo - Le repository existe et est vide (ou créez-le d'abord)
    pause
    exit /b 1
)

echo.
echo =========================================
echo ✓ SUCCÈS!
echo =========================================
echo.
echo Le projet a été déposé avec succès sur:
echo https://github.com/farah650/game
echo.
echo Vous pouvez maintenant accéder au repository en ligne.
echo.

git log --oneline -1
echo.
pause

endlocal

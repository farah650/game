#!/usr/bin/env python3
"""
Script pour télécharger JavaFX SDK et compiler les fichiers avec JavaFX
"""
import os
import sys
import subprocess
import urllib.request
import zipfile
from pathlib import Path

# Configuration
JAVA_HOME = r"C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64"
PROJECT_DIR = r"c:\Users\malek\Desktop\JeuStateProject"
JAVAFX_DIR = os.path.join(PROJECT_DIR, "javafx-sdk")
LIBS_DIR = os.path.join(PROJECT_DIR, "libs")
OUT_DIR = os.path.join(PROJECT_DIR, "out")

JAVAC = os.path.join(JAVA_HOME, "bin", "javac.exe")

# JavaFX SDK URL (Windows)
JAVAFX_SDK_URL = "https://gluonhq.com/download/javafx-sdk-25.0.1-windows-x64.zip"
JAVAFX_SDK_ZIP = os.path.join(PROJECT_DIR, "javafx-sdk.zip")

def download_javafx_sdk():
    """Télécharger JavaFX SDK"""
    print("\n" + "="*50)
    print("Téléchargement de JavaFX SDK...")
    print("="*50)
    
    if os.path.exists(JAVAFX_DIR):
        print("✓ JavaFX SDK existe déjà")
        return True
    
    if os.path.exists(JAVAFX_SDK_ZIP):
        print("✓ Fichier ZIP existe déjà")
    else:
        print(f"Téléchargement depuis {JAVAFX_SDK_URL}...")
        try:
            urllib.request.urlretrieve(JAVAFX_SDK_URL, JAVAFX_SDK_ZIP)
            print(f"✓ Téléchargé: {JAVAFX_SDK_ZIP}")
        except Exception as e:
            print(f"✗ Erreur: {e}")
            print("\nNote: Essayez de télécharger manuellement de:")
            print("  https://gluonhq.com/products/javafx/")
            return False
    
    # Extraire le ZIP
    print(f"\nExtraction de {JAVAFX_SDK_ZIP}...")
    try:
        with zipfile.ZipFile(JAVAFX_SDK_ZIP, 'r') as zip_ref:
            zip_ref.extractall(PROJECT_DIR)
        
        # Renommer le répertoire extrait
        extracted_dir = None
        for item in os.listdir(PROJECT_DIR):
            if item.startswith("javafx-sdk") and os.path.isdir(os.path.join(PROJECT_DIR, item)):
                extracted_dir = os.path.join(PROJECT_DIR, item)
                if item != "javafx-sdk":
                    os.rename(extracted_dir, JAVAFX_DIR)
                break
        
        print(f"✓ Extraction terminée: {JAVAFX_DIR}")
        return True
    
    except Exception as e:
        print(f"✗ Erreur lors de l'extraction: {e}")
        return False

def compile_javafx_files():
    """Compiler GameApp et GameAppSwing avec JavaFX"""
    print("\n" + "="*50)
    print("Compilation des fichiers avec JavaFX...")
    print("="*50 + "\n")
    
    os.chdir(PROJECT_DIR)
    
    # Chemin vers javafx.controls
    javafx_lib = os.path.join(JAVAFX_DIR, "lib")
    
    if not os.path.exists(javafx_lib):
        print(f"✗ Répertoire JavaFX lib non trouvé: {javafx_lib}")
        return False
    
    # Lister tous les JARs dans javafx-sdk/lib
    javafx_jars = []
    for jar in os.listdir(javafx_lib):
        if jar.endswith(".jar"):
            javafx_jars.append(os.path.join(javafx_lib, jar))
    
    # Ajouter les JARs Log4J
    for jar in os.listdir(LIBS_DIR):
        if jar.endswith(".jar"):
            javafx_jars.append(os.path.join(LIBS_DIR, jar))
    
    classpath = ";".join(javafx_jars)
    
    # Compiler GameApp et GameAppSwing
    javafx_files = ["GameApp.java", "GameAppSwing.java"]
    
    print(f"Compilation de {len(javafx_files)} fichiers avec JavaFX...")
    print(f"Fichiers: {', '.join(javafx_files)}\n")
    
    # Module JavaFX
    module_path = javafx_lib
    add_modules = "javafx.controls,javafx.fxml"
    
    cmd = [
        JAVAC,
        "-d", OUT_DIR,
        "-cp", classpath,
        "--module-path", module_path,
        "--add-modules", add_modules
    ]
    cmd.extend(javafx_files)
    
    try:
        result = subprocess.run(cmd, capture_output=True, text=True)
        
        if result.returncode == 0:
            print("✓ Compilation avec JavaFX réussie!")
            
            # Vérifier les fichiers .class
            if os.path.exists(os.path.join(OUT_DIR, "GameApp.class")):
                print("✓ GameApp.class généré")
            if os.path.exists(os.path.join(OUT_DIR, "GameAppSwing.class")):
                print("✓ GameAppSwing.class généré")
            
            return True
        else:
            print("✗ Erreurs de compilation:")
            print(result.stderr)
            return False
    
    except Exception as e:
        print(f"✗ Erreur lors de la compilation: {e}")
        return False

def main():
    """Fonction principale"""
    print("\n" + "="*50)
    print("Configuration JavaFX et Compilation")
    print("="*50)
    
    # Télécharger JavaFX SDK
    if not download_javafx_sdk():
        print("\n⚠️  Impossible de télécharger JavaFX SDK automatiquement")
        print("Vous pouvez télécharger manuellement de: https://gluonhq.com/products/javafx/")
        print("Puis extraire dans le répertoire du projet")
        return 1
    
    # Compiler les fichiers avec JavaFX
    if compile_javafx_files():
        print("\n" + "="*50)
        print("✓ SUCCÈS: Tous les fichiers ont été compilés!")
        print("="*50 + "\n")
        return 0
    else:
        print("\n" + "="*50)
        print("✗ ERREUR: Compilation avec JavaFX échouée")
        print("="*50 + "\n")
        return 1

if __name__ == "__main__":
    sys.exit(main())

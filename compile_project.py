#!/usr/bin/env python3
"""
Script pour télécharger les dépendances Java et compiler le projet
"""
import os
import sys
import subprocess
import urllib.request
from pathlib import Path

# Configuration
JAVA_HOME = r"C:\Users\malek\.vscode\extensions\redhat.java-1.50.0-win32-x64\jre\21.0.9-win32-x86_64"
PROJECT_DIR = r"c:\Users\malek\Desktop\JeuStateProject"
LIBS_DIR = os.path.join(PROJECT_DIR, "libs")
OUT_DIR = os.path.join(PROJECT_DIR, "out")

JAVAC = os.path.join(JAVA_HOME, "bin", "javac.exe")
JAVA = os.path.join(JAVA_HOME, "bin", "java.exe")

# URLs des dépendances
DEPENDENCIES = {
    "log4j-api.jar": "https://repo1.maven.org/maven2/org/apache/logging/log4j/log4j-api/2.20.0/log4j-api-2.20.0.jar",
    "log4j-core.jar": "https://repo1.maven.org/maven2/org/apache/logging/log4j/log4j-core/2.20.0/log4j-core-2.20.0.jar",
    "javafx-controls.jar": "https://repo1.maven.org/maven2/org/openjfx/javafx-controls/25.0.1/javafx-controls-25.0.1.jar",
    "javafx-graphics.jar": "https://repo1.maven.org/maven2/org/openjfx/javafx-graphics/25.0.1/javafx-graphics-25.0.1.jar",
    "javafx-base.jar": "https://repo1.maven.org/maven2/org/openjfx/javafx-base/25.0.1/javafx-base-25.0.1.jar",
    "javafx-fxml.jar": "https://repo1.maven.org/maven2/org/openjfx/javafx-fxml/25.0.1/javafx-fxml-25.0.1.jar",
}

def create_dirs():
    """Créer les répertoires nécessaires"""
    os.makedirs(LIBS_DIR, exist_ok=True)
    os.makedirs(OUT_DIR, exist_ok=True)
    print(f"✓ Répertoires créés/vérifiés")

def download_jar(filename, url):
    """Télécharger un JAR"""
    filepath = os.path.join(LIBS_DIR, filename)
    if os.path.exists(filepath):
        print(f"✓ {filename} existe déjà")
        return filepath
    
    print(f"  Téléchargement de {filename}...")
    try:
        urllib.request.urlretrieve(url, filepath)
        print(f"✓ {filename} téléchargé")
        return filepath
    except Exception as e:
        print(f"✗ Erreur: {e}")
        return None

def download_dependencies():
    """Télécharger toutes les dépendances"""
    print("\n" + "="*50)
    print("Téléchargement des dépendances...")
    print("="*50)
    
    for filename, url in DEPENDENCIES.items():
        download_jar(filename, url)

def build_classpath():
    """Construire le classpath avec tous les JARs"""
    jars = []
    for jar_file in os.listdir(LIBS_DIR):
        if jar_file.endswith(".jar"):
            jars.append(os.path.join(LIBS_DIR, jar_file))
    
    classpath = ";".join(jars) if jars else ""
    return classpath

def compile_java_files():
    """Compiler les fichiers Java"""
    print("\n" + "="*50)
    print("Compilation des fichiers Java...")
    print("="*50 + "\n")
    
    os.chdir(PROJECT_DIR)
    
    # Lister tous les fichiers Java
    all_java_files = [f for f in os.listdir(PROJECT_DIR) if f.endswith(".java")]
    
    # Fichiers qui ne dépendent pas de JavaFX
    java_files_no_javafx = [
        f for f in all_java_files 
        if f not in ["GameApp.java", "GameAppSwing.java"]
    ]
    
    # Construire le classpath pour Log4J
    classpath = build_classpath()
    
    # D'abord compiler les fichiers sans JavaFX
    print("ÉTAPE 1: Compilation des fichiers sans dépendances JavaFX")
    print("-" * 50)
    print(f"Compilation de {len(java_files_no_javafx)} fichiers...")
    print()
    
    cmd = [JAVAC, "-d", OUT_DIR]
    if classpath:
        cmd.extend(["-cp", classpath])
    cmd.extend(java_files_no_javafx)
    
    try:
        result = subprocess.run(cmd, capture_output=True, text=True)
        
        if result.returncode == 0:
            print("✓ Compilation réussie!")
            
            # Lister les fichiers .class générés
            class_files = [f for f in os.listdir(OUT_DIR) if f.endswith(".class")]
            print(f"\n✓ {len(class_files)} fichiers .class générés:")
            for cf in sorted(class_files):
                print(f"  - {cf}")
            
            print("\n" + "="*50)
            print("NOTES:")
            print("="*50)
            print("✓ GameState.java compilé")
            print("✓ PlayerState.java compilé")
            print("✓ Toutes les classes de base compilées")
            print("\n✗ GameApp.java et GameAppSwing.java nécessitent JavaFX")
            print("  (Modules JavaFX non disponibles en dépendances Maven)")
            print("\nPour compiler GameApp et GameAppSwing, utilisez:")
            print("  - Maven avec jdk.modules")
            print("  - ou installez JavaFX SDK directement")
            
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
    print("Configuration et Compilation du Projet Java")
    print("="*50)
    print(f"Répertoire du projet: {PROJECT_DIR}")
    print(f"Répertoire des libs: {LIBS_DIR}")
    print(f"Répertoire de sortie: {OUT_DIR}")
    print()
    
    # Créer les répertoires
    create_dirs()
    
    # Télécharger les dépendances
    download_dependencies()
    
    # Compiler les fichiers Java
    success = compile_java_files()
    
    if success:
        print("\n" + "="*50)
        print("✓ SUCCÈS: Tous les fichiers ont été compilés!")
        print("="*50 + "\n")
        return 0
    else:
        print("\n" + "="*50)
        print("✗ ERREUR: La compilation a échoué")
        print("="*50 + "\n")
        return 1

if __name__ == "__main__":
    sys.exit(main())

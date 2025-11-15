# Exercice 1 – Calculatrice sécurisée
---

### Objectif

Illustrer la gestion des exceptions en Java en implémentant une classe `Calculator` capable d’effectuer les opérations de base, et en capturant les erreurs (notamment la division par zéro) dans le programme de test.

---

### Description

- **Classe `Calculator`** : fournit les opérations arithmétiques de base (`add`, `sub`, `mul`, `div`).  
- **Méthode `div`** : vérifie si le dénominateur vaut zéro et lance une `ArithmeticException` avec un message clair si nécessaire.  
- **Programme de test `MainCalc`** : utilise `try-catch-finally` pour gérer les exceptions et afficher un message utilisateur.  
- **Bloc `finally`** : s’exécute toujours, utile pour libérer des ressources ou effectuer un traitement de fin.

---

### Exemple d’utilisation

- Créer une instance de `Calculator`  
- Effectuer une division valide (ex: `10 / 2`)  
- Tenter une division par zéro (ex: `10 / 0`) et capturer l’exception  

---

### Résultat attendu

<img width="1112" height="357" alt="TP91" src="https://github.com/user-attachments/assets/0e88ca62-ac1d-4411-8252-93f7b0b3fedb" />

---

# Exercice 2 – Lecture d’un fichier de nombres
---

### Objectif

Apprendre à lire un fichier texte ligne par ligne, convertir son contenu en entiers et gérer les exceptions liées à l’E/S et au format des données.

---

### Description

- **Classe `FileUtil`** : utilitaire pour lire un fichier de nombres entiers.  
- **Méthode `readNumbers(String path)`** : 
  - Lit chaque ligne, supprime les espaces superflus et ignore les lignes vides.  
  - Convertit les lignes en entiers (`Integer.parseInt`).  
  - Gère les exceptions : `IOException` (fichier inaccessible) et `NumberFormatException` (ligne non entière).  
- **Programme `MainFile`** : appelle `FileUtil.readNumbers()` et affiche la liste des nombres lus.

---

### Exemple d’utilisation

- Créer un fichier `numbers.txt` dans le répertoire de travail, par exemple :

---

### Résultat attendu

<img width="1110" height="368" alt="TP92" src="https://github.com/user-attachments/assets/fb3d6788-a7ac-4716-b805-16cf337876e6" />

---

# Exercice 3 – Validation d’utilisateur
---

### Objectif

Apprendre à définir et lancer des exceptions personnalisées en Java pour valider les données d’un objet `User` et gérer proprement les erreurs de validation.

---

### Description

- **Classe `InvalidUserException`** : exception personnalisée héritée de `Exception` (checked), avec un constructeur qui prend un message explicatif.  
- **Classe `User`** : possède les attributs `nom` et `age`.  
  - Méthode `validate()` :  
    - Lance `InvalidUserException` si le nom est vide ou null.  
    - Lance `InvalidUserException` si l’âge est inférieur à 18 ans.  
  - Redéfinition de `toString()` pour un affichage clair.  
- **Programme `MainUser`** : crée plusieurs `User` et tente leur validation dans un bloc `try-catch`, affichant un message clair en cas d’erreur.

---

### Résultat attendu

<img width="1117" height="371" alt="TP93" src="https://github.com/user-attachments/assets/d3e0629e-d115-40e1-b24b-fee08789f77d" />







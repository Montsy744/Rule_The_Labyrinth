# Projet Labyrinthe

Ce dépôt contient l’implémentation Java du projet SAE Labyrinthe.

---

## Structure du projet

- `src/` - Fichiers du code source
- `README.md` - Documentation du projet

## Prérequis

- Java 11 ou version supérieure

## Comment exécuter

1. Compiler les fichiers sources :
    ```bash
    javac -d bin src/*.java
    ```
2. Exécuter la classe principale :
    ```bash
    java -cp bin Main
    ```

---

## Ce que l'on aimerait implémenter : 

- Un mode de jeu libre avec un labyrinthe de taille donné par le joueur et avec génération aléatoire.
- Un mode progression avec des niveau déjà fait.
- Un systeme de sauvegarde pour chaque joueur.
- Un systeme de niveau (xp) correspondant a son niveau atteint dans le mode progression.
- Une interface graphique en JavaFX.
- un systeme d'obstacle qui bloque le chemin d'un labyrinthe avec un outils a trouvé dans le labyrinthe qui permet de le franchire.

## détails sur les obstacles : 

| obstacle       | moyen de le franchir |
|---------------------------------------|
| planche        | hache                |
| rocher         | pioche               |
| liane          | cisaille             |
| gouffre        | grappin              |
| monstre        | épée                 |
| porte          | crochet              |
| gaz toxique    | masque à gaz         |
| lab sous eau   | 30 sec max dedans    |
| sphinx(bassem) | énigme               |

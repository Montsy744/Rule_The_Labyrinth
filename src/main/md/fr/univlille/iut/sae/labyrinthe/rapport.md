---
title: SAE S3.02 -- Rapport de sae
subtitle: Groupe I6_SAE3.3
author: Hugo Straseele, Valentino Paganin, Martin Morenville, Sewan Hamida 
date: 2025
---

# 1 Investissement dans le projet

Le groupe *I6* est composé de **STRASEELE Hugo**, **PAGANIN Valentino**, **MORENVILLE Martin**, **HAMIDA sewan**. Pour ce qui est de l'investissement de chaque membre, respectivement 52% pour **STRASEELE Hugo**, 29% pour **PAGANIN Valentino**, 12% pour **MORENVILLE Martin** et 7% pour **HAMIDA sewan**. Pour calculer ces pourcentage nous avons utiliser le nombre de push de chacun avec les nombres de pushs totaux qui sont récupérable avec la commande `git shortlog -s -n`. En sachant que ces pourcentage peuvent être éronné de quelque pourcent car nos commit peuvent être de taille différente

***

# 2 Structures de données pour les labyrinthes

## Labyrinthes aléatoires et parfaits : structure commune

Pour représenter **tous les types de labyrinthes** (aléatoires et parfaits), nous utilisons une **structure matricielle bidimensionnelle** dans la classe **`Maze`**.

**Structure principale :**
```java
private Cellule[][] grid;
```

Cette grille est un **tableau 2D d'objets `Cellule`**, où chaque cellule peut être :
- Un **mur** (`CelluleFactory.WALL`)
- Un **chemin** (`CelluleFactory.PATH`)
- Une **sortie** (`CelluleFactory.END`)
- Une **cellule avec item** (`ItemCellule`)
- Une **cellule avec obstacle** (`ObstacleCellule`)

**Justification de cette structure :**
- **Accès en temps constant O(1)** pour vérifier le type de cellule à une position (x, y) : `grid[y][x]`
- **Simplicité d'implémentation** pour l'affichage graphique grâce à l'indexation directe
- **Cohérence** entre tous les types de génération (aléatoire et parfait)
- **Flexibilité** : utilisation du pattern Factory pour créer différents types de cellules

## Différences selon le type de génération

### Génération aléatoire (`GenerationType.RANDOM`)
Classe : **`MazeGenerator.addWallsAlea()`**

La grille est générée en parcourant toutes les positions et en plaçant aléatoirement des murs selon un pourcentage défini :
```java
if (rdm.nextInt(100) < percentWall) {
    grid[i][j] = CelluleFactory.createWall(0);
}
```

Le labyrinthe est régénéré jusqu'à ce qu'un chemin entre l'entrée et la sortie existe (vérification avec `estPossible()`).

### Génération parfaite (`GenerationType.PATH_MERGING`)
Classe : **`MazeGenerator.generateByPathMerging()`**

**Algorithme utilisé :** Fusion de chemins (Path Merging)

**Structures auxiliaires spécifiques aux labyrinthes parfaits :**

1. **Identification des chemins par ID unique** :
   ```java
   grid[i][j] = CelluleFactory.createPath(idx++);
   ```
   Chaque cellule de chemin possède un identifiant unique lors de l'initialisation.

2. **Liste de tous les murs internes** :
   ```java
   private ArrayList<Position> centPercentWall;
   ```
   Stocke les positions de 100% des murs pour pouvoir les réduire selon le pourcentage souhaité.

3. **HashSet pour compter les chemins distincts** :
   ```java
   private static int countUniquePathIds(Cellule[][] grid) {
       HashSet<Integer> ids = new HashSet<>();
       // ...
   }
   ```
   Permet de savoir combien de chemins isolés existent encore.

4. **Stack pour la fusion de chemins** :
   ```java
   private static void fusionChemin(Cellule[][] grid, int oldVal, int newVal, Position pos) {
       Stack<Position> pile = new Stack<>();
       // ...
   }
   ```
   Utilise une pile pour parcourir et fusionner tous les chemins ayant le même ID.

**Avantages de cette approche pour les labyrinthes parfaits :**
- **Garantie mathématique** qu'il existe un unique chemin entre deux points quelconques
- **Pas de boucles** dans le labyrinthe (propriété d'arbre)
- **Contrôle précis du pourcentage de murs** grâce à la liste `centPercentWall`
- **Génération déterministe** : un seul essai suffit (contrairement à la génération aléatoire)

## Structures auxiliaires pour les éléments du jeu

**Pour les items** (classe **`Maze`**) :
```java
private List<Item> items;
```
Liste permettant de stocker tous les items du labyrinthe. Accès en O(n) lors de la recherche d'un item à une position donnée via `getItemAt(Position pos)`.

**Pour les obstacles** (classe **`Maze`**) :
```java
private List<Obstacle> obstacles;
```
Liste stockant tous les obstacles. Accès en O(n) via `getObstacleAt(Position pos)`.

**Pour le placement intelligent** (labyrinthes parfaits uniquement) :
- **`Queue<Position>`** et **`Map<Position, Position>`** : utilisées dans `findSimplePathBFS()` pour trouver un chemin avec l'algorithme BFS (Breadth-First Search)
- **`Set<Position>`** : pour marquer les positions visitées lors du BFS

**Pour l'inventaire du joueur** (classe **`Player`**, non fournie) :
Probablement une `List<Item>` ou `Set<ItemType>` stockant les items collectés.

## Complexités algorithmiques

| Opération | Complexité | Structure utilisée |
|-----------|------------|-------------------|
| Accès à une cellule | O(1) | `Cellule[][] grid` |
| Vérification si mur | O(1) | `grid[y][x].getType()` |
| Recherche d'un item à une position | O(n) | `List<Item>` |
| Recherche d'un obstacle à une position | O(n) | `List<Obstacle>` |
| Vérification chemin possible | O(largeur × hauteur) | BFS avec Stack/Queue |

---

**Remarque :** Nous avons choisi de maintenir la structure matricielle pour les labyrinthes parfaits plutôt que d'utiliser un graphe avec listes d'adjacence, car elle offre un bon compromis entre simplicité d'implémentation, performance d'accès et compatibilité avec l'affichage graphique. L'utilisation d'IDs uniques dans les cellules lors de la génération par fusion de chemins permet de conserver les avantages algorithmiques d'une représentation par graphe tout en gardant la simplicité d'accès de la matrice.

***

# 3 Algorithmes de génération

***

# 4 Efficacité

***

# 5 Complément et Bilan 
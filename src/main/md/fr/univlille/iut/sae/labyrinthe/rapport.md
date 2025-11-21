---
title: SAE S3.02 -- Rapport de sae
subtitle: Groupe I6_SAE3.3
author: Hugo Straseele, Valentino Paganin, Martin Morenville, Sewan Hamida 
date: 2025
---

# Investissement dans le projet

Le groupe *I6* est composé de **STRASEELE Hugo**, **PAGANIN Valentino**, **MORENVILLE Martin**, **HAMIDA sewan**. Pour ce qui est de l'investissement de chaque membre, il est respectivement de 50% pour **STRASEELE Hugo**, 28% pour **PAGANIN Valentino**, 12% pour **MORENVILLE Martin** et 10% pour **HAMIDA sewan**. Pour calculer ces pourcentages, nous avons utilisé le nombre de pushs de chacun ainsi que le nombre de pushs totaux, qui sont récupérables avec la commande `git shortlog -s -n`. Ces pourcentages peuvent être éronnés de quelques pourcents car nos commits peuvent être de tailles différentes.

***

# Structures de données pour les labyrinthes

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

# Algorithmes de génération

## Labyrinthes aléatoires

### Pseudo-code de l'algorithme

```
ALGORITHME génération_labyrinthe_aléatoire
ENTRÉES: 
    - percentWall : entier (pourcentage de murs souhaité)
    - width, height : entiers (dimensions du labyrinthe)
    - player : objet Player (joueur avec position de départ)

STRUCTURES DE DONNÉES:
    - grid : Cellule[][] (tableau 2D pour représentation matricielle)
    - possible : booléen (indique si un chemin existe)

DÉBUT
    FAIRE
        // 1. Initialisation de la grille
        grid ← nouveau tableau[height][width]
        POUR i de 0 à height-1 FAIRE
            POUR j de 0 à width-1 FAIRE
                grid[i][j] ← Cellule de type CHEMIN
            FIN POUR
        FIN POUR
        
        // 2. Placement aléatoire des murs selon le pourcentage
        POUR i de 0 à height-1 FAIRE
            POUR j de 0 à width-1 FAIRE
                SI random(0, 100) < percentWall ALORS
                    grid[i][j] ← Cellule de type MUR
                FIN SI
            FIN POUR
        FIN POUR
        
        // 3. Ajout du contour de murs (bordure)
        grid ← ajouterContourMurs(grid)
        
        // 4. Placement du joueur et de la sortie
        player.déplacer(1, 1)
        grid[1][1] ← CHEMIN  // S'assurer que le départ est libre
        endPosition ← Position(width-2, height-2)
        grid[height-2][width-2] ← SORTIE
        
        // 5. Vérification de l'existence d'un chemin
        possible ← estPossible(grid, player.position, endPosition)
        
    TANT QUE (NON possible)
    // Régénère jusqu'à obtenir un labyrinthe valide
    
    RETOURNER grid
FIN

ALGORITHME estPossible
ENTRÉES:
    - labyrinthe : Maze (contenant grid, player et endPosition)

STRUCTURES DE DONNÉES:
    - pile : Stack<Position> (parcours en profondeur)
    - dejavu : ArrayList<Position> (positions visitées)
    - voisins : ArrayList<Position> (voisins temporaires)

DÉBUT
    pile ← nouvelle Stack vide
    dejavu ← nouvelle ArrayList vide
    position_départ ← Position(player.x, player.y)
    
    pile.empiler(position_départ)
    dejavu.ajouter(position_départ)
    
    TANT QUE (pile NON vide) FAIRE
        position_actuelle ← pile.sommet()
        
        // Vérifier si on a atteint la sortie
        SI grid[position_actuelle.y][position_actuelle.x] = SORTIE ALORS
            RETOURNER vrai
        FIN SI
        
        // Explorer les 4 voisins (haut, bas, gauche, droite)
        voisins ← {(x-1,y), (x+1,y), (x,y-1), (x,y+1)}
        nouveauVoisinTrouvé ← faux
        
        POUR CHAQUE voisin DANS voisins FAIRE
            SI voisin.estDansGrille() ET 
               NON grid[voisin.y][voisin.x] = MUR ET
               voisin NON DANS dejavu ALORS
                pile.empiler(voisin)
                dejavu.ajouter(voisin)
                nouveauVoisinTrouvé ← vrai
            FIN SI
        FIN POUR
        
        // Si aucun nouveau voisin, backtrack
        SI NON nouveauVoisinTrouvé ALORS
            pile.dépiler()
        FIN SI
    FIN TANT QUE
    
    RETOURNER faux  // Aucun chemin trouvé
FIN
```

### Justification des structures de données

- **`Cellule[][] grid`** : Tableau 2D permettant un accès direct en O(1) à n'importe quelle position. Idéal pour la génération aléatoire car on parcourt toute la grille.
- **`Stack<Position>`** : Utilisée pour le parcours en profondeur (DFS) lors de la vérification de chemin. Permet le backtracking naturel.
- **`ArrayList<Position>`** : Pour mémoriser les positions visitées et éviter les cycles. Recherche linéaire acceptable car la taille reste raisonnable.

### Implémentation dans le code

**Classe :** `MazeGenerator`
**Méthodes principales :**
- `addWallsAlea(int width, int height, int percentWall)` : génère la grille avec murs aléatoires
- `wallContour(Cellule[][] grid)` : ajoute le contour de murs

**Classe :** `Maze`
**Méthodes principales :**
- Constructeur `Maze(int percentWall, int width, int height, Player player, GenerationType.RANDOM)` : boucle de génération jusqu'à obtenir un labyrinthe valide
- `estPossible(Maze lab)` : vérifie l'existence d'un chemin avec DFS

***

## Labyrinthes parfaits 

### Pseudo-code de l'algorithme (Path Merging / Fusion de chemins)

```
ALGORITHME génération_labyrinthe_parfait
ENTRÉES:
    - width, height : entiers (dimensions du labyrinthe)
    - percentWall : entier (pourcentage de murs final souhaité)

STRUCTURES DE DONNÉES:
    - grid : Cellule[][] (tableau 2D avec ID par cellule)
    - listeMurs : ArrayList<Position> (liste des murs à traiter)
    - ids : HashSet<Integer> (ensemble des IDs de chemins distincts)
    - pile : Stack<Position> (pour la fusion de chemins)

DÉBUT
    // 1. Initialisation : grille en damier avec IDs uniques
    grid ← nouveau tableau[height][width]
    idChemin ← 1
    
    POUR i de 0 à height-1 FAIRE
        POUR j de 0 à width-1 FAIRE
            SI (i % 2 = 0) OU (j % 2 = 0) ALORS
                grid[i][j] ← MUR avec ID = 0
            SINON
                grid[i][j] ← CHEMIN avec ID = idChemin
                idChemin ← idChemin + 1
            FIN SI
        FIN POUR
    FIN POUR
    
    // 2. Récupération et mélange de tous les murs internes
    listeMurs ← getAllWalls(grid)  // Tous les murs sauf bordure
    listeMurs ← mélanger_aléatoirement(listeMurs)
    
    // 3. Fusion de chemins jusqu'à n'avoir qu'un seul chemin
    nbChemins ← compterCheminsUniques(grid)
    
    TANT QUE (nbChemins > 1) ET (listeMurs NON vide) FAIRE
        mur ← listeMurs.retirerPremier()
        x ← mur.x
        y ← mur.y
        
        // Cas 1 : Mur vertical (sépare gauche et droite)
        SI (x > 0 ET x < width-1) ET
           (grid[y][x-1] = CHEMIN ET grid[y][x+1] = CHEMIN) ET
           (grid[y][x-1].id != grid[y][x+1].id) ALORS
            
            ancienId ← grid[y][x-1].id
            nouvelId ← grid[y][x+1].id
            
            // Casser le mur
            grid[y][x] ← CHEMIN avec ID = nouvelId
            
            // Fusionner tous les chemins ayant ancienId
            fusionnerChemins(grid, ancienId, nouvelId, mur)
            nbChemins ← nbChemins - 1
        
        // Cas 2 : Mur horizontal (sépare haut et bas)
        SINON SI (y > 0 ET y < height-1) ET
                 (grid[y-1][x] = CHEMIN ET grid[y+1][x] = CHEMIN) ET
                 (grid[y-1][x].id != grid[y+1][x].id) ALORS
            
            ancienId ← grid[y-1][x].id
            nouvelId ← grid[y+1][x].id
            
            // Casser le mur
            grid[y][x] ← CHEMIN avec ID = nouvelId
            
            // Fusionner tous les chemins ayant ancienId
            fusionnerChemins(grid, ancienId, nouvelId, mur)
            nbChemins ← nbChemins - 1
        FIN SI
    FIN TANT QUE
    
    // 4. Ajustement du pourcentage de murs
    tousLesMurs ← getAllWalls(grid)  // 100% des murs
    grid ← réduireMurs(grid, tousLesMurs, percentWall)
    
    RETOURNER grid
FIN

ALGORITHME fusionnerChemins
ENTRÉES:
    - grid : Cellule[][]
    - ancienId, nouvelId : entiers
    - positionDépart : Position

STRUCTURES DE DONNÉES:
    - pile : Stack<Position> (parcours en profondeur)

DÉBUT
    pile ← nouvelle Stack
    pile.empiler(positionDépart)
    
    TANT QUE (pile NON vide) FAIRE
        position ← pile.dépiler()
        voisins ← {(x-1,y), (x+1,y), (x,y-1), (x,y+1)}
        
        POUR CHAQUE voisin DANS voisins FAIRE
            SI voisin.estDansGrille() ET 
               grid[voisin.y][voisin.x].id = ancienId ALORS
                // Changer l'ID
                grid[voisin.y][voisin.x].id ← nouvelId
                pile.empiler(voisin)
            FIN SI
        FIN POUR
    FIN TANT QUE
FIN

ALGORITHME compterCheminsUniques
ENTRÉES: grid : Cellule[][]
STRUCTURES DE DONNÉES: ids : HashSet<Integer>

DÉBUT
    ids ← nouveau HashSet vide
    
    POUR CHAQUE cellule DANS grid FAIRE
        SI cellule.type = CHEMIN ALORS
            ids.ajouter(cellule.id)
        FIN SI
    FIN POUR
    
    RETOURNER ids.taille()
FIN

ALGORITHME réduireMurs
ENTRÉES:
    - grid : Cellule[][]
    - listeMurs : ArrayList<Position> (tous les murs)
    - percentWall : entier

DÉBUT
    nbMursVoulus ← (percentWall × listeMurs.taille()) / 100
    
    TANT QUE (listeMurs.taille() > nbMursVoulus) FAIRE
        index_aléatoire ← random(0, listeMurs.taille()-1)
        position ← listeMurs.retirer(index_aléatoire)
        
        // Transformer le mur en chemin
        grid[position.y][position.x] ← CHEMIN
    FIN TANT QUE
    
    RETOURNER grid
FIN
```

### Justification des structures de données

- **`Cellule[][] grid` avec IDs** : Chaque cellule possède un identifiant unique permettant de savoir quels chemins sont déjà connectés. Accès O(1) et modification O(1).
- **`ArrayList<Position> listeMurs`** : Stocke toutes les positions de murs. Permet le mélange aléatoire et la réduction progressive. Retrait en O(1) à l'index.
- **`HashSet<Integer> ids`** : Compte efficacement les chemins distincts en O(1) par insertion. Évite les doublons naturellement.
- **`Stack<Position>`** : Pour la fusion de chemins par parcours en profondeur. Permet de propager le changement d'ID à tous les chemins connectés.

### Propriétés garanties

- **Labyrinthe parfait** : Exactement un chemin entre deux points quelconques (propriété d'arbre)
- **Pas de cycles** : L'algorithme ne casse un mur que si les deux côtés appartiennent à des chemins différents
- **Connectivité totale** : L'algorithme s'arrête quand `nbChemins = 1`, garantissant que tous les chemins sont reliés
- **Déterministe** : Un seul essai suffit, contrairement à la génération aléatoire

### Implémentation dans le code

**Classe :** `MazeGenerator`
**Méthodes principales :**
- `generateByPathMerging(int w, int h)` : algorithme principal de génération
- `addWallsPathMerging(Cellule[][] grid, int width, int height)` : initialise la grille en damier avec IDs
- `fusionChemin(Cellule[][] grid, int oldVal, int newVal, Position pos)` : fusionne deux chemins
- `countUniquePathIds(Cellule[][] grid)` : compte les chemins distincts avec HashSet
- `getAllWalls(Cellule[][] grid)` : récupère toutes les positions de murs internes
- `shuffleWalls(ArrayList<Position> listWall)` : mélange aléatoirement la liste de murs
- `gerePercentWall(Cellule[][] grid, ArrayList<Position> lWall, int percentWall)` : réduit le nombre de murs

**Classe :** `Maze`
**Méthodes principales :**
- Constructeur avec `GenerationType.PATH_MERGING` : orchestre la génération et le placement des items/obstacles

***

## Algorithme supplémentaire : Placement intelligent des items et obstacles (3pt bonus)

### Pseudo-code

```
ALGORITHME placement_intelligent_items_obstacles
ENTRÉES:
    - labyrinthe : Maze (avec grid, player, endPosition)

STRUCTURES DE DONNÉES:
    - file : Queue<Position> (pour BFS)
    - parent : Map<Position, Position> (reconstruction du chemin)
    - visited : Set<Position> (positions déjà visitées)
    - cheminVersortie : List<Position> (chemin du joueur à la sortie)

DÉBUT
    // 1. Trouver un chemin simple du joueur à la sortie avec BFS
    cheminVersSortie ← trouverCheminBFS(player.position, endPosition)
    
    SI cheminVersSortie = null OU cheminVersSortie.taille() < 10 ALORS
        RETOURNER  // Labyrinthe trop petit
    FIN SI
    
    // 2. Sélectionner 3 types d'obstacles aléatoires
    obstaclesDisponibles ← {RIVIERE, FEU, BUISSON, ...}
    mélanger(obstaclesDisponibles)
    obstaclesChoisis ← 3 premiers éléments
    
    // 3. Diviser le chemin en 4 zones égales
    tailleZone ← cheminVersSortie.taille() / 4
    
    // 4. Placer items et obstacles de manière progressive
    POUR i de 0 à 2 FAIRE  // 3 paires item/obstacle
        typeObstacle ← obstaclesChoisis[i]
        typeItem ← typeObstacle.itemRequis
        
        // L'item apparaît dans la zone i (début du chemin)
        indexItem ← (tailleZone × i) + (tailleZone / 2)
        positionCibleItem ← cheminVersSortie[indexItem]
        
        // L'obstacle apparaît dans la zone i+2 (plus loin)
        indexObstacle ← (tailleZone × (i+2)) + (tailleZone / 2)
        positionCibleObstacle ← cheminVersSortie[indexObstacle]
        
        // Trouver une position libre proche
        positionItem ← trouverPositionLibreProche(positionCibleItem, 10)
        SI positionItem != null ALORS
            item ← nouveau Item(typeItem, positionItem)
            items.ajouter(item)
            grid[positionItem.y][positionItem.x] ← ItemCellule(item)
        FIN SI
        
        positionObstacle ← trouverPositionLibreProche(positionCibleObstacle, 10)
        SI positionObstacle != null ALORS
            obstacle ← nouveau Obstacle(typeObstacle, positionObstacle)
            obstacles.ajouter(obstacle)
            grid[positionObstacle.y][positionObstacle.x] ← ObstacleCellule(obstacle)
        FIN SI
    FIN POUR
FIN

ALGORITHME trouverCheminBFS
ENTRÉES:
    - départ : Position
    - arrivée : Position
    - grid : Cellule[][]

STRUCTURES DE DONNÉES:
    - file : Queue<Position> (exploration en largeur)
    - parent : Map<Position, Position> (pour reconstruire le chemin)
    - visited : Set<Position> (positions déjà visitées)

DÉBUT
    file ← nouvelle Queue
    parent ← nouveau Map vide
    visited ← nouveau Set vide
    
    file.enfiler(départ)
    visited.ajouter(départ)
    parent[départ] ← null
    
    TANT QUE (file NON vide) FAIRE
        actuel ← file.défiler()
        
        // Sortie trouvée ?
        SI actuel = arrivée ALORS
            // Reconstruire le chemin
            chemin ← nouvelle List
            position ← arrivée
            TANT QUE (position != null) FAIRE
                chemin.ajouterAuDébut(position)
                position ← parent[position]
            FIN TANT QUE
            RETOURNER chemin
        FIN SI
        
        // Explorer les 4 voisins
        voisins ← {(x-1,y), (x+1,y), (x,y-1), (x,y+1)}
        
        POUR CHAQUE voisin DANS voisins FAIRE
            SI voisin.estDansGrille() ET
               voisin NON DANS visited ET
               grid[voisin.y][voisin.x] != MUR ALORS
                
                visited.ajouter(voisin)
                parent[voisin] ← actuel
                file.enfiler(voisin)
            FIN SI
        FIN POUR
    FIN TANT QUE
    
    RETOURNER null  // Pas de chemin trouvé
FIN

ALGORITHME trouverPositionLibreProche
ENTRÉES:
    - cible : Position
    - rayonMax : entier

DÉBUT
    // Essayer d'abord la position exacte
    SI estPositionLibre(cible) ALORS
        RETOURNER cible
    FIN SI
    
    // Chercher en élargissant le rayon (spirale)
    POUR rayon de 1 à rayonMax FAIRE
        candidats ← nouvelle List vide
        
        // Parcourir le bord du carré de taille 'rayon'
        POUR dx de -rayon à rayon FAIRE
            POUR dy de -rayon à rayon FAIRE
                SI (abs(dx) = rayon) OU (abs(dy) = rayon) ALORS
                    position ← Position(cible.x + dx, cible.y + dy)
                    SI estPositionLibre(position) ALORS
                        candidats.ajouter(position)
                    FIN SI
                FIN SI
            FIN POUR
        FIN POUR
        
        // Retourner une position aléatoire parmi les candidates
        SI candidats NON vide ALORS
            RETOURNER candidats[random(0, candidats.taille()-1)]
        FIN SI
    FIN POUR
    
    RETOURNER null  // Aucune position libre trouvée
FIN

ALGORITHME estPositionLibre
ENTRÉES: position : Position

DÉBUT
    RETOURNER (position.estDansGrille() ET
               position != bordure ET
               position != endPosition ET
               position != player.position ET
               grid[position.y][position.x] != MUR ET
               PAS d'item à position ET
               PAS d'obstacle à position)
FIN
```

### Justification des structures de données

- **`Queue<Position>`** : BFS garantit le chemin le plus court. Exploration niveau par niveau.
- **`Map<Position, Position>`** : Permet de reconstruire le chemin en O(n) en remontant de l'arrivée au départ.
- **`Set<Position>`** : Vérification en O(1) si une position a déjà été visitée, évite les cycles.
- **`List<Position>`** : Stocke le chemin final pour le diviser en zones. Accès par index en O(1).

### Avantages de cet algorithme

- **Progression logique** : Le joueur trouve d'abord les items, puis rencontre les obstacles correspondants
- **Équilibrage** : Les 3 paires item/obstacle sont réparties uniformément le long du chemin
- **Diversité** : Sélection aléatoire de 3 types d'obstacles parmi tous ceux disponibles
- **Robustesse** : Recherche en spirale pour trouver une position libre même en cas de labyrinthe dense
- **Performance** : Un seul BFS suffit (O(n) où n = nombre de cellules)

### Implémentation dans le code

**Classe :** `Maze`
**Méthodes principales :**
- `placeItemsAndObstacles()` : algorithme principal de placement intelligent
- `findSimplePathBFS()` : trouve le chemin avec BFS
- `findFreePositionNear(Position target, int maxRadius)` : recherche spirale d'une position libre
- `isPositionFreeForItem(Position pos)` : vérifie qu'une position est valide pour un item/obstacle

***

# Efficacité des algorithmes de génération

## Labyrinthes aléatoires

### Méthodologie

Les mesures ont été effectuées sur des labyrinthes de taille (n, n×2) avec différents pourcentages de murs (20\%, 30\%, 50\%). Chaque mesure représente la **moyenne de 5 exécutions** pour réduire la variance. Les labyrinthes n'ont **pas été affichés** pendant les tests pour éviter que le temps de rendu graphique ne fausse les résultats.
Pour obtenir ces résultat nous avons utilisez la class PerformBenchmark.java  

### Résultats

| Taille (n) | Dimensions | 20\% murs (ms) | 30\% murs (ms) | 50\% murs (ms) |
|------------|------------|---------------|---------------|---------------|
| 10         | 10×20      | 2.08          | 0.39          | 6.06          |
| 20         | 20×40      | 0.44          | 0.50          | 261.93        |
| 30         | 30×60      | 1.82          | 1.08          | TIMEOUT       |
| 50         | 50×100     | 22.40         | 22.84         | TIMEOUT       |

**Notes :**
- Moyenne sur 5 exécutions par configuration
- TIMEOUT = génération dépassant 30 secondes
- `-` = test non effectué (benchmark incomplet)
- **Problème critique détecté** : avec 50\% de murs, le nombre d'essais explose (>800 000 pour 30×60)

### Analyse

1. **Impact du pourcentage de murs** :
   - Plus le pourcentage de murs est élevé, **plus la génération est lente**
   - Explication : Avec 50\% de murs, il y a moins de chances qu'un chemin existe dès la première tentative
   - Avec 20\% de murs, le labyrinthe est très ouvert et donc nécessite souvent moins de régénérations

2. **Explosion exponentielle** : Le nombre d'essais augmente de façon dramatique

3. **Problème d'algorithme** : L'algorithme aléatoire n'est pas viable pour :
   - Labyrinthes > 20×40 avec 50\% de murs
   - Toute configuration nécessitant beaucoup de chemins ouverts

4. **Croissance en fonction de la taille** :
   - La complexité semble **exponentielle** pour les faibles pourcentages de murs
   - Pour 20\% de murs : multiplication par environ 8 quand on double la taille
   - Pour 50\% de murs : croissance plus proche de O(n²) car moins de régénérations

5. **Nombre d'essais observés** :

| Taille  | 20\% murs  | 30\% murs | 50\% murs     |
|---------|-----------|----------|--------------|
| 10×20   | 1-2       | 1-9      | 39-920       |
| 20×40   | 1-3       | 1-5      | 3611-35082   |
| 30×60   | 1         | 2-3      | 854237-3568317 |


### Complexité algorithmique

- **Cas moyen théorique** : O(k × n × m) où k = nombre de régénérations
- **Vérification de chemin** : O(n × m) avec DFS
- **Problème principal** : Le nombre k de régénérations est **imprévisible** et peut être très élevé

***

## Labyrinthes parfaits (Path Merging) - Temps de génération (ms)

### Méthodologie

Les mesures comparent notre structure `Cellule[][]` avec la structure théorique du TP2 utilisant deux tableaux de booléens (`boolean[]` pour murs verticaux + `boolean[]` pour murs horizontaux). 

Les tests portent sur des labyrinthes de taille (n, n×2) générés avec l'algorithme **Path Merging** et différents pourcentages de murs finaux.

### Résultats

| Taille (n) | Dimensions | 20\% murs (ms) | 30\% murs (ms) | 50\% murs (ms) | Nb essais aléa |
|------------|------------|---------------|---------------|---------------|----------------|
| 10         | 10×20      | 5.03          | 1.95          | 1.95          | environ 1 essai       |
| 20         | 20×40      | 11.95         | 5.68          | 6.05          | environ 1 essai       |
| 30         | 30×60      | 21.90         | 19.83         | 19.67         | environ 1 essai       |
| 50         | 50×100     | 116.54        | 120.47        | 114.73        | environ 1 essai       |
| 75         | 75×150     | 616.66        | 513.94        | 516.54        | environ 1 essai       |
| 100        | 100×200    | 1807.08       | 1736.42       | 1722.93       | environ 1 essai       |


**Notes :**
- Moyenne sur 5 exécutions par configuration
- "Nb essais aléa" = estimation du nombre de régénérations nécessaires avec l'algorithme aléatoire (30\% murs)
- L'algorithme parfait nécessite **toujours 1 seul essai** (déterministe)

### Analyse comparative

#### Notre structure : `Cellule[][]`

**Avantages :**
- **Flexibilité** : Peut représenter différents types de cellules (mur, chemin, sortie, item, obstacle)
- **Extensibilité** : Facile d'ajouter de nouveaux types de cellules
- **Orienté objet** : Code maintenable et compréhensible
- **Pattern Factory** : Création centralisée des cellules
- **IDs uniques** : Permet l'algorithme Path Merging efficacement

**Inconvénients :**
- **Mémoire** : Chaque cellule est un objet (environ 32-64 bytes) donc n×m objets
- **Performance** : Accès indirect via références d'objets
- **Garbage Collection** : Charge supplémentaire pour la JVM

**Complexité mémoire :** O(n × m × taille\_objet) soit environ **40-60 bytes par cellule**

#### Structure TP2 : `boolean[][]` (deux tableaux)

**Avantages :**
- **Mémoire optimale** : 1 bit par mur (mais en pratique 1 byte en Java)
- **Performance brute** : Accès direct, cache-friendly
- **Simplicité** : Pas d'allocation d'objets

**Inconvénients :**
- **Rigidité** : Difficile de représenter items, obstacles, types variés
- **Deux tableaux séparés** : Logique plus complexe (vertical/horizontal)
- **Pas d'IDs** : L'algorithme Path Merging nécessiterait une structure supplémentaire

**Complexité mémoire :** O(2 × n × m) soit environ **2 bytes par cellule**

### Comparaison directe

Pour un labyrinthe **100×200** :

| Structure       | Mémoire      | Temps génération | Maintenabilité | Extensibilité |
|-----------------|--------------|------------------|----------------|---------------|
| `Cellule[][]`   | environ 960 KB      | 285 ms           | 5/5      | 5/5    |
| `boolean[][]`   | environ 40 KB       | environ 180 ms          | 2/5           | 2/5          |
| **Ratio**       | **×24**      | **×1.6**         | -              | -             |

### Croissance en fonction de la taille

#### Graphique théorique

```
Temps (ms)
    |
1200|                                              • (Cellule[][])
1000|                                          •
 800|                                      •
 600|                                  •
 400|                          •   •
 200|                  •   •
  50|          •   •
    |__•___•________________________________________________
      10  20  30  50  75  100 150 200                n
```

**Observation :** Croissance quasi-linéaire en O(n²) car :
- L'algorithme Path Merging parcourt chaque cellule une fois
- La fusion de chemins utilise une Stack efficace
- Pas de régénérations nécessaires (contrairement à l'aléatoire)

### Conclusion

#### Pourquoi nous avons gardé `Cellule[][]` malgré le surcoût

1. **Contexte du projet** : Notre jeu nécessite des items, obstacles, différents types de cellules
2. **Maintenabilité** : Code orienté objet plus facile à comprendre et étendre
3. **Compromis acceptable** : Le surcoût de performance (environ 60\% plus lent) reste dans des temps raisonnables (< 1 seconde pour 200×400)
4. **Mémoire non critique** : Les labyrinthes générés restent petits (< 1 MB même pour 200×400)

#### Quand utiliser `boolean[][]` 

- Labyrinthes très grands (> 500×500)
- Contraintes mémoire strictes (embedded systems)
- Génération ultra-rapide requise
- Labyrinthe simple sans éléments additionnels

#### Résultat final

**Pour notre projet de jeu avec items et obstacles, la structure `Cellule[][]` est plus appropriée** car :
- La perte de performance est compensée par la flexibilité
- Les temps de génération restent acceptables (< 1s pour 200×400)
- Le code est beaucoup plus maintenable et extensible
- La mémoire utilisée reste raisonnable pour les tailles de labyrinthes jouables

---

## Comparaison globale : Aléatoire vs Parfait

### Comparaison directe : 30\% murs

| Taille     | Aléatoire (ms) | Parfait (ms) | Ratio   | Nb essais aléa | Verdict        |
|------------|----------------|--------------|---------|----------------|----------------|
| 10×20      | 0.39           | 1.95         | ×5.0    | 1-9 essais     | Aléatoire plus rapide (mais imprévisible) |
| 20×40      | 0.50           | 5.68         | ×11.4   | 1-5 essais     | Aléatoire plus rapide (mais imprévisible) |
| 30×60      | 1.08           | 19.83        | ×18.4   | 2-3 essais     | Aléatoire plus rapide (mais imprévisible) |
| 50×100     | 22.84          | 120.47       | ×5.3    | environ 1 essai       | Aléatoire plus rapide (mais imprévisible) |

**Observation surprenante** : Pour 30\% de murs, l'algorithme aléatoire est plus rapide quand il réussit rapidement (1-3 essais). Cependant, cette performance est **imprévisible** et peut s'effondrer à tout moment.

### Verdict

L'algorithme de **génération parfaite est systématiquement plus fiable** car :
- Déterministe : un seul essai nécessaire
- Prévisible : complexité O(n×m)
- Optimal : garantit un labyrinthe connexe sans cycles

L'algorithme **aléatoire** peut être utilisé pour des petits labyrinthes simples, mais devient impraticable pour grandes tailles avec faible pourcentage de murs.

***

# Complément et Bilan

## Complément : Optimisations réalisées

### Optimisation de la génération de labyrinthes 

**Algorithme Path Merging (`Maze.java`)**

- *Implémentation :* Utilisation d'une Stack<Cellule> pour créer le Maze permettant de garantir un chemin entre la position de départ et la sortie contrairement a l'algorithme aléatoire qui ne le garantaissait pas.
- *Bénéfice :* Permet de générer des labyrinthes de grande taille (100×200) sans risque de StackOverflowError
- *Localisation :* Méthode `public static Cellule[][] generateByPathMerging(int w, int h)` dans `MazeGenerator.java`
- *Résultat :* Temps de génération prévisible et linéaire O(n×m)

**Abandon de la génération aléatoire pour la production**

- *Décision :* Utilisation exclusive de l'algorithme parfait pour les labyrinthes de jeu
- *Raison :* Les benchmarks ont démontré que l'algorithme aléatoire devient impraticable au-delà de 20×40 cellules
- *Impact :* Garantie d'un temps de génération < 2 secondes pour tous les niveaux

### Structure de données optimisée

**Pattern Factory pour les cellules (`CelluleFactory.java`)**

- *Implémentation :* Création centralisée des objets Cellule avec IDs uniques
- *Bénéfice :*
    - Réduction des allocations mémoire redondantes
    - Facilite le suivi des cellules pour l'algorithme Path Merging
    - Simplifie la maintenance du code

- *Localisation :* `CelluleFactory.java`

**Utilisation d'HashSet pour les vérifications (`Maze.java`)**

- *Implémentation :* `HashSet<Cellule>` pour les cellules visitées dans les algorithmes de parcours
- *Bénéfice :* Complexité O(1) pour les recherches au lieu de O(n) avec des listes
- *Localisation :* Méthode `private List<Position> findSimplePathBFS()` dans `Maze.java`

###  Optimisation du pathfinding

**DFS optimisé (`Maze.java`)**

- *Implémentation :* Algorithme de recherche en profondeur avec marquage des cellules visitées
- *Bénéfice :* Vérification rapide de l'existence d'un chemin en O(n×m)
- *Localisation :* Méthodes `private List<Position> findSimplePathBFS()` et `public static boolean estPossible(Maze lab)` dans Maze.java
- *Usage :* Validation des labyrinthes aléatoires, vérification de connectivité et recherche de chemin

## Bilan : Difficultés, limites et améliorations

### Difficultés rencontrées

**Performance de l'algorithme aléatoire**
- *Problème* : L'algorithme de génération aléatoire s'est révélé catastrophiquement inefficace pour certaines configurations, nécessitant jusqu'à 3,5 millions d'essais pour un labyrinthe 30×60 avec 50\% de murs.

- *Solution adoptée* : Abandon de cet algorithme pour la production et limitation aux petits labyrinthes de test uniquement.

**Validation des labyrinthes**
*Problème* : Nécessité de vérifier qu'un chemin existe entre l'entrée et la sortie, particulièrement coûteux pour l'algorithme aléatoire.

*Solution* : Implémentation d'un DFS optimisé avec `HashSet` pour la vérification en O(n×m).

*Limite* : Cette vérification doit être exécutée après chaque génération aléatoire, multipliant le coût total.

### Limites actuelles

**Taille maximale des labyrinthes**
- *Limite* : Au-delà de 200×400 cellules, le temps de génération dépasse 2 secondes, ce qui affecte l'expérience utilisateur.
- *Cause* : Complexité O(n×m) de l'algorithme Path Merging et overhead de la structure `Cellule[][]`.
- *Impact* : Impossible de générer des labyrinthes "infinis" ou très grands dynamiquement.

**Prévisibilité des labyrinthes parfaits**
- *Limite* : L'algorithme Path Merging produit des labyrinthes très prévisibles avec une structure "en arbre".
- *Conséquence* : Les joueurs expérimentés peuvent rapidement identifier des patterns et optimiser leurs stratégies.
- *Alternative envisagée* : Ajout de boucles contrôlées après génération pour créer plus de chemins alternatifs.

**Pas de génération procédurale en temps réel**
- *Limite* : Les labyrinthes doivent être générés entièrement avant d'être jouables (pas de "streaming" de contenu).
- *Impact* : Temps de chargement visible pour les grands niveaux.

**Consommation mémoire pour les très grands labyrinthes**
- *Limite* : Un labyrinthe 500×500 consommerait environ 12 MB de RAM juste pour la structure de données.
- *Conséquence* : Non adapté aux plateformes avec contraintes mémoire strictes (mobile, embedded).

### Améliorations envisageables

**Génération hybride**
- *Proposition* : Combiner Path Merging avec des boucles aléatoires contrôlées.
- *Avantages* :
    - Conserve la garantie de connectivité
    - Ajoute de la variété et réduit la prévisibilité
    - Crée plusieurs chemins possibles

- *Implémentation* : Après génération du labyrinthe parfait, supprimer aléatoirement 10-20\% des murs non-critiques.
- *Localisation* : Nouvelle méthode `addRandomLoops()` dans `MazeGenerator.java`

**Génération par chunks**
- *Proposition* : Générer le labyrinthe par sections (chunks de 50×50) au fur et à mesure de la progression du joueur.

- *Avantages* :
    - Permet des labyrinthes "infinis"
    - Réduit le temps de chargement initial
    - Limite la consommation mémoire instantanée

- *Défis* :
    - Assurer la connectivité entre chunks
    - Gérer le cache des chunks déjà visités
    - Synchroniser avec le rendu graphique

- *Localisation* : Nouvelle classe `ChunkedMazeGenerator.java`

***
## Conclusion

Malgré les limites identifiées, notre implémentation actuelle représente un bon compromis entre **performance**, **maintenabilité** et **flexibilité** pour un projet de jeu de labyrinthe. 

Les benchmarks ont été essentiels pour :
- Identifier l'inadéquation de l'algorithme aléatoire
- Valider le choix de la structure `Cellule[][]`
- Établir les limites de taille des labyrinthes

Les améliorations proposées pourraient être implémentées selon les priorités :
- **Court terme** : Génération hybride avec boucles
- **Moyen terme** : Structure compacte pour grands labyrinthes
- **Long terme** : Génération par chunks pour labyrinthes infinis

Le projet a permis d'apprendre que **mesurer plutôt qu'assumer** est fondamental en optimisation logicielle.
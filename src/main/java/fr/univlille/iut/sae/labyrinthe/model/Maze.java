package fr.univlille.iut.sae.labyrinthe.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.Stack;

import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.CelluleFactory;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ItemCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ObstacleCellule;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.ItemType;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Obstacle;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.ObstacleType;
import fr.univlille.iut.sae.labyrinthe.view.MazeObserver;

/**
 * Représente un labyrinthe composé d'une grille de cellules.
 * <p>
 * Le labyrinthe peut être généré de différentes manières selon le type de génération choisi :
 * <ul>
 *     <li>{@link GenerationType#RANDOM} : génération aléatoire simple avec un pourcentage de murs défini.</li>
 *     <li>{@link GenerationType#PATH_MERGING} : génération par fusion de chemins garantissant la connectivité.</li>
 *     <li>{@link GenerationType#NOGENERATION} : aucune génération, utile pour les tests.</li>
 * </ul>
 * Le labyrinthe contient un joueur, une position de sortie et vérifie toujours la possibilité d’un chemin.
 * </p>
 */
public class Maze implements MazeObservable {

    private List<MazeObserver> observers = new ArrayList<>();

    /** Pourcentage de murs à générer dans le labyrinthe. */
    private int percentWall;

    /** Liste contenant toutes les positions correspondant à des murs (100%). */
    private ArrayList<Position> centPercentWall;

    /** Largeur du labyrinthe (en nombre de cellules). */
    private int width;

    /** Hauteur du labyrinthe (en nombre de cellules). */
    private int height;

    /** Grille représentant le labyrinthe. */
    private Cellule[][] grid;

    /** Indique si un chemin entre l’entrée et la sortie existe. */
    private boolean possible;

    /** Position de la cellule de sortie. */
    private Position endPosition;

    /** Joueur associé au labyrinthe. */
    private Player player;

    /** Type de génération utilisé. */
    private GenerationType generationType;

    private List<Item> items;        
    private List<Obstacle> obstacles;

    /**
     * Constructeur principal permettant de générer un labyrinthe complet selon un type de génération choisi.
     *
     * @param percentWall     Pourcentage de murs à placer.
     * @param width           Largeur du labyrinthe.
     * @param height          Hauteur du labyrinthe.
     * @param player          Joueur associé au labyrinthe.
     * @param type            Type de génération ({@link GenerationType}).
     */
    public Maze(int percentWall, int width, int height, Player player, GenerationType type) {
        this.percentWall = percentWall;
        this.player = player;

        //sassurer que le maze soit bien implenter au joueur pour les notify 
        this.player.setMaze(this);

        this.items = new ArrayList<>();
        this.obstacles = new ArrayList<>();

        this.generationType = type;
        this.grid = new Cellule[height][width];

        // Initialiser avec des cellules par défaut
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                this.grid[i][j] = CelluleFactory.PATH;
            }
        }

        int nb_essai = 0; // pour les tests 

        switch (generationType) {
            case RANDOM:
                do {
                    this.width = width + 1;
                    this.height = height + 1;
                    this.grid = MazeGenerator.addWallsAlea(this.width, this.height, this.percentWall);
                    this.player.seDeplacer(1, 1);
                    this.grid[player.getY()][player.getX()] = CelluleFactory.PATH;
                    this.endPosition = new Position(this.width - 2, this.height - 2);
                    this.grid[endPosition.getY()][endPosition.getX()] = CelluleFactory.END;
                    this.possible = estPossible(this);
                    nb_essai++;
                } while (!possible);
                System.out.println("Nombre d'essais pour générer un labyrinthe possible : " + nb_essai);
                break;

            case PATH_MERGING:
                this.width = width * 2 + 1;
                this.height = height * 2 + 1;
                this.player.seDeplacer(1, 1);
                this.endPosition = new Position(this.width - 2, this.height - 2);
                this.grid = MazeGenerator.generateByPathMerging(this.width, this.height);
                this.grid[this.endPosition.getY()][this.endPosition.getX()] = CelluleFactory.END;
                this.centPercentWall = MazeGenerator.getAllWalls(this.grid);
                this.grid = MazeGenerator.gerePercentWall(this.grid, this.centPercentWall, this.percentWall);
                placeItemsAndObstacles();
                break;

            case NOGENERATION:
                break;
        }
    }

    /**
     * Constructeur par défaut : crée un labyrinthe aléatoire ({@link GenerationType#RANDOM}).
     *
     * @param percentWall Pourcentage de murs.
     * @param width       Largeur du labyrinthe.
     * @param height      Hauteur du labyrinthe.
     * @param player      Joueur associé.
     */
    public Maze(int percentWall, int width, int height, Player player) {
        this(percentWall, width, height, player, GenerationType.RANDOM);
    }

    /**
     * Constructeur de labyrinthe sans joueur défini.
     *
     * @param percentWall Pourcentage de murs.
     * @param width       Largeur.
     * @param height      Hauteur.
     * @param type        Type de génération.
     */
    public Maze(int percentWall, int width, int height, GenerationType type) {
        this(percentWall, width, height, new Player("Player"), type);
    }

    /**
     * Constructeur utilisé pour les tests.
     *
     * @param grid Grille prédéfinie.
     * @param p    Joueur associé.
     */
    public Maze(Cellule[][] grid, Player p) {
        this(0, grid[0].length, grid.length, p, GenerationType.NOGENERATION);
    }

    /**
     * Constructeur à partir d’un objet {@link Step}.
     *
     * @param step   Étape contenant les paramètres de génération.
     * @param player Joueur associé.
     * @param type   Type de génération.
     */
    public Maze(Step step, Player player, GenerationType type) {
        this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, type);
    }

    /**
     * Constructeur à partir d’un objet {@link Step} avec génération aléatoire.
     *
     * @param step   Étape du mode progression.
     * @param player Joueur associé.
     */
    public Maze(Step step, Player player) {
        this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, GenerationType.RANDOM);
    }

    /** @return le joueur associé au labyrinthe */
    public Player getPlayer() {
        return player;
    }

    /** @return la largeur du labyrinthe */
    public int getWidth() {
        return width;
    }

    /** @return la hauteur du labyrinthe */
    public int getHeight() {
        return height;
    }

    /** @return la grille représentant le labyrinthe */
    public Cellule[][] getGrid() {
        return grid;
    }

    /**Modifie la valeur du grid 
     * @param grid nouvelle grille
    */
    public void setGrid(Cellule[][] grid) {
        this.grid = grid;
    }

    /**
     * Ajoute un observateur au labyrinthe.
     * <p>
     * L'observateur sera notifié à chaque modification du labyrinthe via {@link #notifyObservers()}.
     * </p>
     *
     * @param observer l'observateur à ajouter
     */
    @Override
    public void addObserver(MazeObserver observer) {
        observers.add(observer);
    }

    /**
     * Supprime un observateur du labyrinthe.
     * <p>
     * L'observateur ne sera plus notifié des modifications du labyrinthe.
     * </p>
     *
     * @param observer l'observateur à retirer
     */
    @Override    
    public void removeObserver(MazeObserver observer) {
        observers.remove(observer);
    }
    
    /**
     * Notifie tous les observateurs enregistrés d'une modification du labyrinthe.
     * <p>
     * Chaque observateur verra sa méthode {@link MazeObserver#update()} appelée.
     * </p>
     */
    @Override
    public void notifyObservers() {
        for (MazeObserver observer : observers) {
            observer.update();
        }
    }

    /**
     * Vérifie si un labyrinthe est résolvable, c’est-à-dire s’il existe un chemin
     * entre la position du joueur et la sortie.
     *
     * @param lab Le labyrinthe à tester.
     * @return {@code true} si un chemin existe, {@code false} sinon.
     */
    public static boolean estPossible(Maze lab) {
        Stack<Position> pile = new Stack<>();
        Position p = new Position(lab.player.getX(), lab.player.getY());
        ArrayList<Position> dejavu = new ArrayList<>();
        pile.push(p);
        dejavu.add(p);
        ArrayList<Position> voisins = new ArrayList<>();

        while (!pile.isEmpty()) {
            p = pile.peek();
            if (lab.grid[p.getY()][p.getX()].getType().equals(Cellule.END_TYPE)) {
                return true;
            }

            boolean nouveauVoisin = false;
            voisins.clear();
            voisins.add(new Position(p.getX() - 1, p.getY()));
            voisins.add(new Position(p.getX() + 1, p.getY()));
            voisins.add(new Position(p.getX(), p.getY() - 1));
            voisins.add(new Position(p.getX(), p.getY() + 1));

            for (Position v : voisins) {
                int x = v.getX();
                int y = v.getY();
                if (x >= 0 && x < lab.width &&
                        y >= 0 && y < lab.height &&
                        !lab.grid[y][x].getType().equals(Cellule.WALL_TYPE) &&
                        !dejavu.contains(v)) {
                    pile.push(v);
                    dejavu.add(v);
                    nouveauVoisin = true;
                }
            }

            if (!nouveauVoisin) {
                pile.pop();
            }
        }
        return false;
    }

    /**
     * Retourne l’objet {@link Item} présent à une position donnée.
     * <p>
     * La méthode parcourt la liste des items et renvoie celui qui :
     * - n’a pas encore été ramassé,
     * - possède la même position que celle fournie.
     * </p>
     *
     * @param pos la position à vérifier
     * @return l’item à cette position, ou {@code null} s’il n’y en a pas
     */
    public Item getItemAt(Position pos) {
        for (Item item : items) {
            if (!item.isCollected() && item.getPosition().equals(pos)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Retourne l’obstacle présent à une position donnée.
     * <p>
     * La méthode parcourt la liste des obstacles et renvoie celui dont
     * la position correspond exactement à celle fournie.
     * </p>
     *
     * @param pos la position à vérifier
     * @return l’obstacle situé à cette position, ou {@code null} s’il n’y en a pas
     */
    public Obstacle getObstacleAt(Position pos) {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.getPosition().equals(pos)) {
                return obstacle;
            }
        }
        return null;
    }

    /**
     * Renvoie la liste complète des items présents dans le labyrinthe.
     *
     * @return une liste contenant tous les items
     */
    public List<Item> getItems() { return items; }

    /**
     * Renvoie la liste complète des obstacles présents dans le labyrinthe.
     *
     * @return une liste contenant tous les obstacles
     */
    public List<Obstacle> getObstacles() { return obstacles; }

    /**
     * Place les items et obstacles de manière à garantir qu'on peut toujours progresser
     * SEULEMENT pour les labyrinthes de 50x50 ou plus grand
     */
    private void placeItemsAndObstacles() {
        try {
            java.io.PrintWriter writer = new java.io.PrintWriter("debug_items.txt", "UTF-8");
            
            writer.println("========================================");
            writer.println("DÉBUT placeItemsAndObstacles()");
            writer.println("Taille: " + this.width + " x " + this.height);
            
            if (this.width < 50 || this.height < 50) {
                writer.println("ABANDON: Labyrinthe trop petit");
                writer.close();
                return;
            }
            
            writer.println("Taille OK");
            
            List<ObstacleType> availableObstacles = new ArrayList<>(Arrays.asList(ObstacleType.values()));
            Collections.shuffle(availableObstacles);
            List<ObstacleType> selectedObstacles = availableObstacles.subList(0, 3);
            
            writer.println("Obstacles sélectionnés: " + selectedObstacles);
            
            writer.println("Recherche du chemin...");
            List<Position> pathToExit = findSimplePathBFS();
            
            if (pathToExit == null || pathToExit.size() < 10) {
                writer.println("ABANDON: Chemin trop court ou inexistant");
                writer.close();
                return;
            }

            writer.println("Chemin trouvé: " + pathToExit.size() + " positions");

            int zoneSize = pathToExit.size() / 4;
            writer.println("Taille de zone: " + zoneSize);
            
            for (int i = 0; i < selectedObstacles.size(); i++) {
                ObstacleType obstacleType = selectedObstacles.get(i);
                ItemType itemType = obstacleType.getRequiredItem();
                
                writer.println("\n--- Paire " + (i+1) + "/3 ---");
                
                int itemIndex = zoneSize * i + zoneSize / 2;
                int obstacleIndex = zoneSize * (i + 1) + zoneSize / 2;
                
                itemIndex = Math.max(1, Math.min(itemIndex, pathToExit.size() - 2));
                obstacleIndex = Math.max(1, Math.min(obstacleIndex, pathToExit.size() - 2));
                
                writer.println("Index item: " + itemIndex + ", Index obstacle: " + obstacleIndex);
                
                Position itemPos = findFreePositionNear(pathToExit.get(itemIndex), 10);
                if (itemPos != null) {
                    Item item = new Item(itemType, itemPos);
                    items.add(item);
                    this.grid[itemPos.getY()][itemPos.getX()] = new ItemCellule(item);
                    
                    writer.println("Item " + itemType + " placé à (" + itemPos.getX() + ", " + itemPos.getY() + ")");
                    writer.println("  Type de cellule: '" + this.grid[itemPos.getY()][itemPos.getX()].getType() + "'");
                    writer.println("  ITEM_TYPE = '" + Cellule.ITEM_TYPE + "'");
                    writer.println("  Égal ? " + this.grid[itemPos.getY()][itemPos.getX()].getType().equals(Cellule.ITEM_TYPE));
                } else {
                    writer.println("ERREUR: Impossible de placer l'item " + itemType);
                }

                Position obstaclePos = findFreePositionNear(pathToExit.get(obstacleIndex), 10);
                if (obstaclePos != null) {
                    Obstacle obstacle = new Obstacle(obstacleType, obstaclePos);
                    obstacles.add(obstacle);
                    this.grid[obstaclePos.getY()][obstaclePos.getX()] = new ObstacleCellule(obstacle);
                    
                    writer.println("Obstacle " + obstacleType + " placé à (" + obstaclePos.getX() + ", " + obstaclePos.getY() + ")");
                    writer.println("  Type de cellule: '" + this.grid[obstaclePos.getY()][obstaclePos.getX()].getType() + "'");
                } else {
                    writer.println("ERREUR: Impossible de placer l'obstacle " + obstacleType);
                }
            }
            
            writer.println("\nRÉSUMÉ:");
            writer.println("  Items placés: " + items.size());
            writer.println("  Obstacles placés: " + obstacles.size());
            writer.println("========================================");
            
            writer.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Le reste de votre code normal sans le try/catch
    }

    /**
     * Trouve un chemin simple du joueur à la sortie avec UN SEUL BFS
     */
    private List<Position> findSimplePathBFS() {
        Queue<Position> queue = new LinkedList<>();
        Map<Position, Position> parent = new HashMap<>();
        Set<Position> visited = new HashSet<>();
        
        Position start = new Position(player.getX(), player.getY());
        Position end = endPosition;
        
        queue.add(start);
        visited.add(start);
        parent.put(start, null);
        
        int iterations = 0;
        
        while (!queue.isEmpty()) {
            iterations++;
            
            // Sécurité : mais normalement ne devrait jamais être atteint
            if (iterations > width * height * 2) {
                return null;
            }
            
            Position current = queue.poll();
            
            // Sortie trouvée ?
            if (current.equals(end)) {
                // Reconstruire le chemin
                List<Position> path = new ArrayList<>();
                Position p = end;
                while (p != null) {
                    path.add(0, p);
                    p = parent.get(p);
                }
                return path;
            }
            
            // Explorer les 4 voisins
            int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
            
            for (int[] dir : directions) {
                int newX = current.getX() + dir[0];
                int newY = current.getY() + dir[1];
                
                // Vérifier les limites
                if (newX < 0 || newX >= width || newY < 0 || newY >= height) {
                    continue;
                }
                
                Position neighbor = new Position(newX, newY);
                
                // Déjà visité ? IMPORTANT: vérifier AVANT d'ajouter à la queue
                if (visited.contains(neighbor)) {
                    continue;
                }
                
                // Mur ?
                if (grid[newY][newX].getType().equals(Cellule.WALL_TYPE)) {
                    continue;
                }
                
                // Marquer comme visité IMMÉDIATEMENT
                visited.add(neighbor);
                parent.put(neighbor, current);
                queue.add(neighbor);
            }
        }
        return null;
    }

    /**
     * Trouve une position libre près d'une position cible (recherche en spirale)
     */
    private Position findFreePositionNear(Position target, int maxRadius) {
        // Essayer d'abord la position exacte
        if (isPositionFreeForItem(target)) {
            return target;
        }
        
        Random random = new Random();
        
        // Chercher en élargissant le rayon
        for (int radius = 1; radius <= maxRadius; radius++) {
            List<Position> candidates = new ArrayList<>();
            
            // Parcourir le carré de rayon 'radius'
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    // Uniquement le bord du carré (pas l'intérieur)
                    if (Math.abs(dx) == radius || Math.abs(dy) == radius) {
                        Position pos = new Position(target.getX() + dx, target.getY() + dy);
                        if (isPositionFreeForItem(pos)) {
                            candidates.add(pos);
                        }
                    }
                }
            }
            
            // Retourner une position aléatoire parmi les candidates
            if (!candidates.isEmpty()) {
                return candidates.get(random.nextInt(candidates.size()));
            }
        }
        return null;
    }

    /**
     * Vérifie si une position est libre pour placer un item/obstacle
     */
    private boolean isPositionFreeForItem(Position pos) {
        // Hors limites ?
        if (!MazeGenerator.isInBound(grid, pos)) {
            return false;
        }
        
        // Sur le bord ?
        if (pos.getX() == 0 || pos.getX() == width - 1 ||
            pos.getY() == 0 || pos.getY() == height - 1) {
            return false;
        }
        
        // Sur le joueur ou la sortie ?
        if (pos.equals(endPosition) || 
            (pos.getX() == player.getX() && pos.getY() == player.getY())) {
            return false;
        }
        
        // Mur ?
        if (grid[pos.getY()][pos.getX()].getType().equals(Cellule.WALL_TYPE)) {
            return false;
        }
        
        // Déjà occupé ?
        if (getItemAt(pos) != null || getObstacleAt(pos) != null) {
            return false;
        }
        
        return true;
    }
}
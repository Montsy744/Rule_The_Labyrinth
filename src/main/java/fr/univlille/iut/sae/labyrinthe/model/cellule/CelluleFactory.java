package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Factory pour créer des instances de cellules.
 * <p>
 * Cette classe fournit des méthodes statiques pour créer facilement
 * différents types de cellules, ainsi que des instances prédéfinies
 * pour une utilisation simple.
 * </p>
 * 
 * <p>
 * Exemples d'utilisation :
 * <pre>{@code
 * // Utilisation des instances prédéfinies
 * Cellule mur = CelluleFactory.WALL;
 * 
 * // Création d'une cellule avec ID personnalisé
 * Cellule depart = CelluleFactory.createStart(1);
 * 
 * // Création d'une cellule via le type
 * Cellule chemin = CelluleFactory.createCellule("path", 5);
 * }</pre>
 * </p>
 * 
 * @author tonNom
 * @version 2.0
 */
public class CelluleFactory {
    
    // ─────────────────────────────────────────────
    // 🔹 Instances prédéfinies (singletons)
    // ─────────────────────────────────────────────
    
    /** Instance prédéfinie d'une cellule mur. */
    public static final Cellule WALL = new MurCellule(0);
    
    /** Instance prédéfinie d'une cellule chemin. */
    public static final Cellule PATH = new CheminCellule(0);
    
    /** Instance prédéfinie d'une cellule arrivée. */
    public static final Cellule END = new FinCellule(0);
    
    /** Instance prédéfinie d'une cellule obstacle. */
    public static final Cellule OBSTACLE = new ObstacleCellule(0);
    
    /** Instance prédéfinie d'une cellule contenant un objet. */
    public static final Cellule ITEM = new ItemCellule(0);
    
    // ─────────────────────────────────────────────
    // 🔹 Méthodes de création
    // ─────────────────────────────────────────────
    
    /**
     * Crée une cellule en fonction de son type et de son ID.
     * 
     * @param type Le type de cellule ("wall", "path", etc.)
     * @param id   L'identifiant unique
     * @return Une nouvelle instance de Cellule
     * @throws IllegalArgumentException si le type est inconnu
     */
    public static Cellule createCellule(String type, int id) {
        switch (type) {
            case Cellule.WALL_TYPE:
                return new MurCellule(id);
            case Cellule.PATH_TYPE:
                return new CheminCellule(id);
            case Cellule.END_TYPE:
                return new FinCellule(id);
            case Cellule.OBSTACLE_TYPE:
                return new ObstacleCellule(id);
            case Cellule.ITEM_TYPE:
                return new ItemCellule(id);
            default:
                throw new IllegalArgumentException("Type de cellule inconnu : " + type);
        }
    }
    
    /**
     * Crée une cellule avec un ID par défaut (0).
     * 
     * @param type Le type de cellule
     * @return Une nouvelle instance de Cellule
     */
    public static Cellule createCellule(String type) {
        return createCellule(type, 0);
    }
    
    // Méthodes spécifiques pour chaque type
    
    public static Cellule createWall(int id) {
        return new MurCellule(id);
    }
    
    public static Cellule createPath(int id) {
        return new CheminCellule(id);
    }
    
    public static Cellule createEnd(int id) {
        return new FinCellule(id);
    }
    
    public static Cellule createObstacle(int id) {
        return new ObstacleCellule(id);
    }
    
    public static Cellule createItem(int id) {
        return new ItemCellule(id);
    }
    
    public static Cellule createItem(int id, String itemName) {
        return new ItemCellule(id, itemName);
    }
}
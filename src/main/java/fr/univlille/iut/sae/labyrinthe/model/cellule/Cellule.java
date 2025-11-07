package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Interface représentant une cellule du labyrinthe.
 * <p>
 * Chaque cellule possède un type et un identifiant unique.
 * Cette interface permet de définir différents types de cellules
 * via des implémentations spécifiques.
 * </p>
 * 
 * @author Hugo
 * @version 2.0
 */
public interface Cellule {
    
    // ─────────────────────────────────────────────
    // -  Constantes pour les types de cellules
    // ─────────────────────────────────────────────
    
    /** Type représentant un mur. */
    String WALL_TYPE = "wall";
    
    /** Type représentant un chemin accessible. */
    String PATH_TYPE = "path";
    
    /** Type représentant la cellule d'arrivée. */
    String END_TYPE = "end";
    
    /** Type représentant un obstacle spécial. */
    String OBSTACLE_TYPE = "obstacle";
    
    /** Type représentant un objet à ramasser. */
    String ITEM_TYPE = "item";
    
    // ─────────────────────────────────────────────
    // -  Méthodes à implémenter
    // ─────────────────────────────────────────────
    
    /**
     * Retourne le type de la cellule.
     * 
     * @return Le type (ex : "wall", "path", "start")
     */
    String getType();
    
    /**
     * Retourne l'identifiant unique de la cellule.
     * 
     * @return L'identifiant de la cellule
     */
    int getId();
    
    /**
     * Modifie l'identifiant de la cellule.
     * 
     * @param id Nouvel identifiant de la cellule
     */
    void setId(int id);

    /**
     * Retourne si une cellule est marqué ou non
     * 
     * @return un boolean
     */
    boolean isMarqued();

    /**
     * Modifie la marque de la cellule.
     * 
     * @param marqued Nouvel marque de la cellule
     */
    void setMarqued(boolean marqued);
    
    /**
     * Vérifie si la cellule est traversable par le joueur.
     * 
     * @return true si la cellule est traversable, false sinon
     */
    default boolean isTraversable() {
        String type = getType();
        return !WALL_TYPE.equals(type) && !OBSTACLE_TYPE.equals(type);
    }
}
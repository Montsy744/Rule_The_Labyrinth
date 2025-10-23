package fr.univlille.iut.sae.labyrinthe.model;

/**
 * Représente une cellule du labyrinthe.
 * <p>
 * Chaque cellule possède un type (mur, chemin, départ, fin, obstacle, item)
 * ainsi qu’un identifiant unique.  
 * Les types sont définis sous forme de constantes statiques pour simplifier
 * la gestion du labyrinthe et garantir la cohérence des valeurs.
 * </p>
 * 
 * <p>
 * Exemples d'utilisation :
 * <pre>{@code
 * Cellule start = new Cellule(Cellule.START_TYPE, 1);
 * System.out.println(start.getType()); // Affiche "start"
 * }</pre>
 * </p>
 * 
 * @author tonNom
 * @version 1.0
 */
public class Cellule {

    // ─────────────────────────────────────────────
    // 🔹 Constantes pour les types de cellules
    // ─────────────────────────────────────────────

    /** Type représentant un mur. */
    public static final String WALL_TYPE = "wall";

    /** Type représentant un chemin accessible. */
    public static final String PATH_TYPE = "path";

    /** Type représentant la cellule de départ. */
    public static final String START_TYPE = "start";

    /** Type représentant la cellule d’arrivée. */
    public static final String END_TYPE = "end";

    /** Type représentant un obstacle spécial. */
    public static final String OBSTACLE_TYPE = "obstacle";

    /** Type représentant un objet à ramasser. */
    public static final String ITEM_TYPE = "item";

    // ─────────────────────────────────────────────
    // 🔹 Instances statiques prédéfinies
    // ─────────────────────────────────────────────

    /** Instance prédéfinie d'une cellule mur. */
    public static final Cellule WALL = new Cellule(WALL_TYPE, 0);

    /** Instance prédéfinie d'une cellule chemin. */
    public static final Cellule PATH = new Cellule(PATH_TYPE, 0);

    /** Instance prédéfinie d'une cellule départ. */
    public static final Cellule START = new Cellule(START_TYPE, 0);

    /** Instance prédéfinie d'une cellule arrivée. */
    public static final Cellule END = new Cellule(END_TYPE, 0);

    /** Instance prédéfinie d'une cellule obstacle. */
    public static final Cellule OBSTACLE = new Cellule(OBSTACLE_TYPE, 0);

    /** Instance prédéfinie d'une cellule contenant un objet. */
    public static final Cellule ITEM = new Cellule(ITEM_TYPE, 0);

    // ─────────────────────────────────────────────
    // 🔹 Attributs
    // ─────────────────────────────────────────────

    /** Type de la cellule (mur, chemin, départ, etc.). */
    private String type;

    /** Identifiant unique de la cellule. */
    private int id;

    // ─────────────────────────────────────────────
    // 🔹 Constructeurs
    // ─────────────────────────────────────────────

    /**
     * Crée une nouvelle cellule avec un type et un identifiant.
     * 
     * @param type Le type de la cellule (mur, chemin, départ, etc.)
     * @param id   L’identifiant unique de la cellule
     */
    public Cellule(String type, int id) {
        this.type = type;
        this.id = id;
    }

    /**
     * Crée une cellule avec un type et un identifiant par défaut à 0.
     * 
     * @param type Le type de la cellule
     */
    public Cellule(String type) {
        this(type, 0);
    }

    // ─────────────────────────────────────────────
    // 🔹 Accesseurs (getters / setters)
    // ─────────────────────────────────────────────

    /**
     * Retourne le type de la cellule.
     * 
     * @return Le type (ex : "wall", "path", "start")
     */
    public String getType() {
        return type;
    }

    /**
     * Retourne l’identifiant unique de la cellule.
     * 
     * @return L’identifiant de la cellule
     */
    public int getId() {
        return id;
    }

    /**
     * Modifie l'attribut id de la cellule
     * 
     * @param id Nouvel id de la cellule
     */

    public void setId(int id) {
        this.id = id;
    }
}
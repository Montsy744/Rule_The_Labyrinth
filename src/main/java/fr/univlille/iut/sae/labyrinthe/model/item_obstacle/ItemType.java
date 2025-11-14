package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;


/**
 * Enum représentant les différents types d’items disponibles dans le labyrinthe.
 * Chaque type possède un nom affichable et un symbole optionnel utilisé pour l’affichage ou le debug.
 */
public enum ItemType {
    /** Une clé permettant d’ouvrir certains obstacles. */
    KEY("Clé", ""),
    
    /** Un marteau basique pour casser de petits obstacles. */
    HAMMER("Marteau", ""),
    
    /** Une torche pour éclairer des zones sombres. */
    TORCH("Torche", ""),
    
    /** Des bottes améliorant les déplacements du joueur. */
    BOOTS("Bottes", ""),
    
    /** Un marteau puissant permettant de briser des murs lourds. */
    HEAVY_HAMMER("Marteau lourd", ""),
    
    /** Des bottes permettant d’effectuer un double saut. */
    DOUBLE_JUMP_BOOTS("Bottes double-saut", ""),
    
    /** Des gants isolants pour traverser des obstacles électriques. */
    INSULATING_GLOVES("Gants isolants", ""),
    
    /** Une faucille pour couper les ronces et plantes gênantes. */
    THORN_SICKLE("Faucille coupe-ronces", ""),
    
    /** Une cape empêchant les dégâts de chute. */
    ANTI_FALL_CAPE("Cape anti-chute", ""),
    
    /** Un crochet laser pour ouvrir des portes blindées ou grimper. */
    LASER_HOOK("Crochet laser", "");
    
    private final String name;
    private final String pathSymbol;

    /**
     * Constructeur interne d’un type d’item.
     *
     * @param name        nom lisible de l’item
     * @param pathSymbol  chemin vers l'image de l'item
     */
    ItemType(String name, String pathSymbol) {
        this.name = name;
        this.pathSymbol = pathSymbol;
    }

    /**
     * Retourne le nom affichable de l’item.
     *
     * @return le nom de l’item
     */
    public String getName() { return name; }

    /**
     * Retourne le symbole lié à l’item.
     *
     * @return le symbole ou une chaîne vide s’il n’y en a pas
     */
    public String getSymbol() { return pathSymbol; }
}


package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;

/**
 * Enum représentant les différents types d’obstacles présents dans le labyrinthe.
 * Chaque obstacle possède un nom, un symbole éventuel et surtout l’item requis
 * pour être traversé par le joueur.
 */
public enum ObstacleType {

    /** Porte fermée nécessitant une clé. */
    LOCKED_DOOR(ItemType.KEY, "Porte verrouillée", ""),

    /** Mur fragile pouvant être brisé avec un marteau. */
    BROKEN_WALL(ItemType.HAMMER, "Mur fragile", ""),

    /** Passage trop sombre à traverser sans torche. */
    DARK_PASSAGE(ItemType.TORCH, "Passage sombre", ""),

    /** Zone de lave franchissable uniquement avec des bottes adaptées. */
    LAVA(ItemType.BOOTS, "Lave", ""),

    /** Mur fissuré demandant un marteau lourd. */
    CRACKED_WALL(ItemType.HEAVY_HAMMER, "Mur fissuré", ""),

    /** Ravin nécessitant des bottes de double-saut. */
    RAVINE(ItemType.DOUBLE_JUMP_BOOTS, "Ravin", ""),

    /** Barrière électrique traversable avec des gants isolants. */
    ELECTRIC_BARRIER(ItemType.INSULATING_GLOVES, "Barrière électrique", ""),

    /** Champ de ronces coupable uniquement à l’aide d’une faucille. */
    THORN_FIELD(ItemType.THORN_SICKLE, "Champ de ronces", ""),

    /** Sol instable qui s’effondre, nécessitant une cape anti-chute. */
    COLLAPSING_FLOOR(ItemType.ANTI_FALL_CAPE, "Sol qui s'effondre", ""),

    /** Porte blindée demandant un crochet laser. */
    ARMORED_DOOR(ItemType.LASER_HOOK, "Porte blindée", "");

    private final ItemType requiredItem;
    private final String name;
    private final String symbol;

    /**
     * Constructeur interne d’un type d’obstacle.
     *
     * @param requiredItem  l’item nécessaire pour traverser l’obstacle
     * @param name          nom lisible de l’obstacle
     * @param symbol        chemin vers le symbole utilisé pour l’affichage
     */
    ObstacleType(ItemType requiredItem, String name, String symbol) {
        this.requiredItem = requiredItem;
        this.name = name;
        this.symbol = symbol;
    }

    /**
     * Retourne l’item requis pour franchir cet obstacle.
     *
     * @return l’item nécessaire
     */
    public ItemType getRequiredItem() { return requiredItem; }

    /**
     * Retourne le nom de l’obstacle.
     *
     * @return le nom affichable
     */
    public String getName() { return name; }

    /**
     * Retourne le symbole visuel associé à cet obstacle.
     *
     * @return le chemin vers le symbole, ou une chaîne vide s’il n’y en a pas
     */
    public String getSymbol() { return symbol; }
}


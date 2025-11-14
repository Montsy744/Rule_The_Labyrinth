package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;

public enum ObstacleType {
    LOCKED_DOOR(ItemType.KEY, "Porte verrouillée", ""),
    BROKEN_WALL(ItemType.HAMMER, "Mur fragile", ""),
    DARK_PASSAGE(ItemType.TORCH, "Passage sombre", ""),
    LAVA(ItemType.BOOTS, "Lave", ""),
    CRACKED_WALL(ItemType.HEAVY_HAMMER, "Mur fissuré", ""),
    RAVINE(ItemType.DOUBLE_JUMP_BOOTS, "Ravin", ""),
    ELECTRIC_BARRIER(ItemType.INSULATING_GLOVES, "Barrière électrique", ""),
    THORN_FIELD(ItemType.THORN_SICKLE, "Champ de ronces", ""),
    COLLAPSING_FLOOR(ItemType.ANTI_FALL_CAPE, "Sol qui s'effondre", ""),
    ARMORED_DOOR(ItemType.LASER_HOOK, "Porte blindée", "");
    
    private final ItemType requiredItem;
    private final String name;
    private final String symbol;
    
    ObstacleType(ItemType requiredItem, String name, String symbol) {
        this.requiredItem = requiredItem;
        this.name = name;
        this.symbol = symbol;
    }
    
    public ItemType getRequiredItem() { return requiredItem; }
    public String getName() { return name; }
    public String getSymbol() { return symbol; }
}

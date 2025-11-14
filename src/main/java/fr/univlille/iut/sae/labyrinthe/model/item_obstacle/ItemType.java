package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;


public enum ItemType {
    KEY("Clé", ""),
    HAMMER("Marteau", ""),
    TORCH("Torche", ""),
    BOOTS("Bottes", ""),
    HEAVY_HAMMER("Marteau lourd", ""),
    DOUBLE_JUMP_BOOTS("Bottes double-saut", ""),
    INSULATING_GLOVES("Gants isolants", ""),
    THORN_SICKLE("Faucille coupe-ronces", ""),
    ANTI_FALL_CAPE("Cape anti-chute", ""),
    LASER_HOOK("Crochet laser", "");
    
    private final String name;
    private final String pathSymbol;
    
    ItemType(String name, String pathSymbol) {
        this.name = name;
        this.pathSymbol = pathSymbol;
    }
    
    public String getName() { return name; }
    public String getSymbol() { return pathSymbol; }
}

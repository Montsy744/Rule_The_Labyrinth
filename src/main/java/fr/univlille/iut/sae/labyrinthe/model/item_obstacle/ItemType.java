package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;


public enum ItemType {
    KEY("Clé", "🔑"),
    HAMMER("Marteau", "🔨"),
    TORCH("Torche", "🔦"),
    BOOTS("Bottes", "👢");
    
    private final String name;
    private final String pathSymbol;
    
    ItemType(String name, String pathSymbol) {
        this.name = name;
        this.pathSymbol = pathSymbol;
    }
    
    public String getName() { return name; }
    public String getSymbol() { return pathSymbol; }
}

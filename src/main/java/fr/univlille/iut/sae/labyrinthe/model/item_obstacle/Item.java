package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;

import fr.univlille.iut.sae.labyrinthe.model.Position;

public class Item {
    private ItemType type;
    private Position position;
    private boolean collected;
    
    public Item(ItemType type, Position position) {
        this.type = type;
        this.position = position;
        this.collected = false;
    }
    
    public ItemType getType() { return type; }
    public Position getPosition() { return position; }
    public boolean isCollected() { return collected; }
    public void setCollected(boolean collected) { this.collected = collected; }
}

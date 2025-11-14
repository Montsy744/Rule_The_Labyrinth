package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;

import java.util.Set;
import fr.univlille.iut.sae.labyrinthe.model.Position;

public class Obstacle {
    private ObstacleType type;
    private Position position;
    private boolean traversed;
    
    public Obstacle(ObstacleType type, Position position) {
        this.type = type;
        this.position = position;
        this.traversed = false;
    }
    
    public boolean canTraverse(Set<ItemType> inventory) {
        return inventory.contains(type.getRequiredItem());
    }
    
    public ObstacleType getType() { return type; }
    public Position getPosition() { return position; }
    public boolean isTraversed() { return traversed; }
    public void setTraversed(boolean traversed) { this.traversed = traversed; }
}

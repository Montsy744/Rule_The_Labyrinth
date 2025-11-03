package fr.univlille.iut.sae.labyrinthe.model.cellule;
/**
 * Représente une cellule obstacle (non traversable).
 * - pas encore implémenter dans le jeu 
 */
public class ObstacleCellule extends AbstractCellule {
    
    public ObstacleCellule(int id) {
        super(id);
    }
    
    public ObstacleCellule() {
        super();
    }
    
    @Override
    public String getType() {
        return OBSTACLE_TYPE;
    }
    
    @Override
    public boolean isTraversable() {
        return false;
    }
}
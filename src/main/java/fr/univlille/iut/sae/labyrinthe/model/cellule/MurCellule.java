package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente une cellule de type mur (non traversable).
 */
public class MurCellule extends AbstractCellule {
    
    public MurCellule(int id) {
        super(id);
    }
    
    public MurCellule() {
        super();
    }
    
    @Override
    public String getType() {
        return WALL_TYPE;
    }
    
    @Override
    public boolean isTraversable() {
        return false;
    }
}

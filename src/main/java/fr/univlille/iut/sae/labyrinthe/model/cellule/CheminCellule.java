package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente une cellule de type chemin (traversable).
 */
public class CheminCellule extends AbstractCellule {
    
    public CheminCellule(int id) {
        super(id);
    }
    
    public CheminCellule() {
        super();
    }
    
    @Override
    public String getType() {
        return PATH_TYPE;
    }
}

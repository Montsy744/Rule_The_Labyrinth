package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente la cellule d'arrivée du labyrinthe.
 */
public class FinCellule extends AbstractCellule {
    
    public FinCellule(int id) {
        super(id);
    }
    
    public FinCellule() {
        super();
    }
    
    @Override
    public String getType() {
        return END_TYPE;
    }
}
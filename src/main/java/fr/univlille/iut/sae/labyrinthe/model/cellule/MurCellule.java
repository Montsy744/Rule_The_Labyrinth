package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente une cellule de type mur (non traversable).
 * <p>
 * Cette cellule ne peut pas être traversée par le joueur.
 * </p>
 */
public class MurCellule extends AbstractCellule {
    
    /**
     * Constructeur avec identifiant.
     * 
     * @param id L'identifiant unique de la cellule
     */
    public MurCellule(int id) {
        super(id);
    }
    
    /**
     * Constructeur par défaut.
     * <p>
     * L'identifiant est initialisé à 0.
     * </p>
     */
    public MurCellule() {
        super();
    }
    
    /**
     * Retourne le type de la cellule.
     * 
     * @return Le type de cellule ("wall")
     */
    @Override
    public String getType() {
        return WALL_TYPE;
    }
    
    /**
     * Indique si la cellule peut être traversée.
     * 
     * @return false, car un mur n'est pas traversable
     */
    @Override
    public boolean isTraversable() {
        return false;
    }
}

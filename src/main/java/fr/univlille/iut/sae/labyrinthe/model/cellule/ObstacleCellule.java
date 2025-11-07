package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente une cellule obstacle (non traversable).
 * <p>
 * Cette cellule ne peut pas être traversée par le joueur.
 * </p>
 * <p>
 * Remarque : pas encore implémentée dans le jeu.
 * </p>
 */
public class ObstacleCellule extends AbstractCellule {
    
    /**
     * Constructeur avec identifiant.
     * 
     * @param id L'identifiant unique de la cellule
     */
    public ObstacleCellule(int id) {
        super(id);
    }
    
    /**
     * Constructeur par défaut.
     * <p>
     * L'identifiant est initialisé à 0.
     * </p>
     */
    public ObstacleCellule() {
        super();
    }
    
    /**
     * Retourne le type de la cellule.
     * 
     * @return Le type de cellule ("obstacle")
     */
    @Override
    public String getType() {
        return OBSTACLE_TYPE;
    }
    
    /**
     * Indique si la cellule peut être traversée.
     * 
     * @return false, car un obstacle n'est pas traversable
     */
    @Override
    public boolean isTraversable() {
        return false;
    }
}

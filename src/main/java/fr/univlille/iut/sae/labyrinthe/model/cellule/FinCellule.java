package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente une cellule de type arrivée (fin du labyrinthe).
 * <p>
 * Cette cellule correspond à la case objectif que le joueur doit atteindre
 * pour terminer le labyrinthe.
 * </p>
 */
public class FinCellule extends AbstractCellule {
    
    /**
     * Constructeur avec identifiant spécifique.
     * 
     * @param id L'identifiant unique de la cellule
     */
    public FinCellule(int id) {
        super(id);
    }
    
    /**
     * Constructeur par défaut.
     * <p>
     * L'identifiant de la cellule est initialisé à 0.
     * </p>
     */
    public FinCellule() {
        super();
    }
    
    /**
     * Retourne le type de la cellule.
     * 
     * @return Le type de la cellule ("end")
     */
    @Override
    public String getType() {
        return END_TYPE;
    }
}

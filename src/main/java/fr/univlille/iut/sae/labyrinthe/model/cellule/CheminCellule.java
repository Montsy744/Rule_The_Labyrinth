package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente une cellule de type chemin, c'est-à-dire traversable par le joueur.
 * <p>
 * Cette cellule correspond aux cases sur lesquelles le joueur peut se déplacer
 * dans le labyrinthe.
 * </p>
 */
public class CheminCellule extends AbstractCellule {
    
    /**
     * Constructeur avec identifiant spécifique.
     * 
     * @param id L'identifiant unique de la cellule
     */
    public CheminCellule(int id) {
        super(id);
    }
    
    /**
     * Constructeur par défaut.
     * <p>
     * L'identifiant de la cellule est initialisé à 0.
     * </p>
     */
    public CheminCellule() {
        super();
    }
    
    /**
     * Retourne le type de la cellule.
     * 
     * @return Le type de la cellule ("path")
     */
    @Override
    public String getType() {
        return PATH_TYPE;
    }
}

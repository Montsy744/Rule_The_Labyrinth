package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Classe abstraite implémentant les comportements communs à toutes les cellules.
 * <p>
 * Cette classe fournit une implémentation de base pour l'identifiant
 * et définit le constructeur commun. Les classes filles n'ont plus qu'à
 * spécifier leur type spécifique.
 * </p>
 * 
 * @author Hugo
 * @version 2.0
 */
public abstract class AbstractCellule implements Cellule {
    
    /** Identifiant unique de la cellule. */
    protected int id;

    /**marque de la cellule */
    protected boolean marque;
    
    /**
     * Constructeur avec identifiant.
     * 
     * @param id L'identifiant unique de la cellule
     */
    protected AbstractCellule(int id) {
        this.id = id;
    }
    
    /**
     * Constructeur par défaut (id = 0).
     */
    protected AbstractCellule() {
        this(0);
    }
    
    /**
     * Retourne l'identifiant de la cellule.
     * 
     * @return l'identifiant unique de la cellule
     */
    @Override
    public int getId() {
        return id;
    }
    
    /**
     * Définit l'identifiant de la cellule.
     * 
     * @param id le nouvel identifiant de la cellule
     */
    @Override
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retourne si une cellule est marqué ou non
     * 
     * @return un boolean
     */
    @Override
    public boolean isMarqued() {
        return this.marque;
    }

    /**
     * Modifie la marque de la cellule.
     * 
     * @param marqued Nouvel marque de la cellule
     */
    @Override
    public void setMarqued(boolean marque) {
        this.marque = marque;
    }
    
    /**
     * Vérifie l'égalité entre cette cellule et un autre objet.
     * <p>
     * Deux cellules sont considérées comme égales si elles ont le même type
     * et le même identifiant.
     * </p>
     * 
     * @param obj l'objet à comparer
     * @return true si les cellules sont égales, false sinon
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Cellule)) return false;
        Cellule other = (Cellule) obj;
        return this.getType().equals(other.getType()) && this.id == other.getId();
    }
    
    /**
     * Retourne le code de hachage de la cellule.
     * <p>
     * Utilise le type et l'identifiant pour générer un hash unique.
     * </p>
     * 
     * @return le code de hachage de la cellule
     */
    @Override
    public int hashCode() {
        return getType().hashCode() * 31 + id; // ici le 31 est une convention java
    }
}
 
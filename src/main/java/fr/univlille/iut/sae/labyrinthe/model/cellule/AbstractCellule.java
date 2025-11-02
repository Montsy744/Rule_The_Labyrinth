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
    
    @Override
    public int getId() {
        return id;
    }
    
    @Override
    public void setId(int id) {
        this.id = id;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Cellule)) return false;
        Cellule other = (Cellule) obj;
        return this.getType().equals(other.getType()) && this.id == other.getId();
    }
    
    @Override
    public int hashCode() {
        return getType().hashCode() * 31 + id; // ici le 31 est une convention java
    }
}
 
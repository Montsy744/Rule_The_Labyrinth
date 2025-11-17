package fr.univlille.iut.sae.labyrinthe.model.cellule;

import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;

/**
 * Représente une cellule contenant un objet à ramasser.
 * <p>
 * Cette cellule peut contenir un objet identifié par un nom. 
 * Pour l'instant, elle n'est pas encore utilisée dans le jeu.
 * </p>
 */
public class ItemCellule extends AbstractCellule {
    
    /** Nom de l'objet contenu dans la cellule. */
    private Item itemName;
    
    /**
     * Constructeur avec identifiant et nom de l'objet.
     * 
     * @param id L'identifiant unique de la cellule
     * @param itemName Le nom de l'objet contenu
     */
    public ItemCellule(int id, Item itemName) {
        super(id);
        this.itemName = itemName;
    }

    public ItemCellule(Item itemName) {
        super(0);
        this.itemName = itemName;
    }
    
    /**
     * Constructeur avec identifiant uniquement.
     * <p>
     * L'objet par défaut est nommé "item".
     * </p>
     * 
     * @param id L'identifiant unique de la cellule
     */
    public ItemCellule(int id) {
        this(id, null);
    }
    
    /**
     * Constructeur par défaut.
     * <p>
     * L'identifiant est initialisé à 0 et l'objet à "item".
     * </p>
     */
    public ItemCellule() {
        this(0);
    }
    
    /**
     * Retourne le type de la cellule.
     * 
     * @return Le type de cellule ("item")
     */
    @Override
    public String getType() {
        return ITEM_TYPE;
    }
    
    /**
     * Retourne le nom de l'objet contenu dans la cellule.
     * 
     * @return Le nom de l'objet
     */
    public Item getItemName() {
        return itemName;
    }
    
    /**
     * Définit le nom de l'objet contenu dans la cellule.
     * 
     * @param itemName Le nouveau nom de l'objet
     */
    public void setItemName(Item itemName) {
        this.itemName = itemName;
    }
}

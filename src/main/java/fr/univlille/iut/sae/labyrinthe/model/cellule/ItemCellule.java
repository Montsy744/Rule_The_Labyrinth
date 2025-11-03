package fr.univlille.iut.sae.labyrinthe.model.cellule;

/**
 * Représente une cellule contenant un objet à ramasser.
 * - pas encor implémenter dans le jeu
 */
public class ItemCellule extends AbstractCellule {
    
    private String itemName;
    
    public ItemCellule(int id, String itemName) {
        super(id);
        this.itemName = itemName;
    }
    
    public ItemCellule(int id) {
        this(id, "item");
    }
    
    public ItemCellule() {
        this(0);
    }
    
    @Override
    public String getType() {
        return ITEM_TYPE;
    }
    
    public String getItemName() {
        return itemName;
    }
    
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
}
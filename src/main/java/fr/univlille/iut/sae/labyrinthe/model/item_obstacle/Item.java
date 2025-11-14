package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;

import fr.univlille.iut.sae.labyrinthe.model.Position;

/**
 * Représente un item présent dans le labyrinthe.
 * Chaque item possède un type, une position et un état indiquant s’il a été collecté.
 */
public class Item {
    private ItemType type;
    private Position position;
    private boolean collected;

    /**
     * Crée un nouvel item avec un type et une position donnés.
     * L’item est non collecté par défaut.
     *
     * @param type      le type de l’item (ex : marteau, clé…)
     * @param position  la position de l’item dans le labyrinthe
     */
    public Item(ItemType type, Position position) {
        this.type = type;
        this.position = position;
        this.collected = false;
    }

    /**
     * Retourne le type de l’item.
     *
     * @return le type associé
     */
    public ItemType getType() { return type; }

    /**
     * Retourne la position de l’item dans le labyrinthe.
     *
     * @return la position de l’item
     */
    public Position getPosition() { return position; }

    /**
     * Indique si l’item a déjà été collecté par le joueur.
     *
     * @return true si l’item est collecté, false sinon
     */
    public boolean isCollected() { return collected; }

    /**
     * Modifie l’état de collecte de l’item.
     *
     * @param collected true si l’item est désormais collecté
     */
    public void setCollected(boolean collected) { this.collected = collected; }
}


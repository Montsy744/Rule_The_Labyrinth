package fr.univlille.iut.sae.labyrinthe.model.item_obstacle;

import java.util.Set;
import fr.univlille.iut.sae.labyrinthe.model.Position;

/**
 * Représente un obstacle présent dans le labyrinthe.
 * Chaque obstacle possède un type, une position et un état indiquant s’il a été traversé.
 */
public class Obstacle {
    private ObstacleType type;
    private Position position;
    private boolean traversed;

    /**
     * Crée un nouvel obstacle avec un type et une position donnés.
     * L’obstacle est non traversé par défaut.
     *
     * @param type      le type d’obstacle (mur, ronces, porte, etc.)
     * @param position  la position de l’obstacle dans le labyrinthe
     */
    public Obstacle(ObstacleType type, Position position) {
        this.type = type;
        this.position = position;
        this.traversed = false;
    }

    /**
     * Vérifie si le joueur peut traverser cet obstacle en fonction
     * des items présents dans son inventaire.
     *
     * @param inventory l’ensemble des items collectés par le joueur
     * @return true si l’item requis par l’obstacle est présent, false sinon
     */
    public boolean canTraverse(Set<ItemType> inventory) {
        return inventory.contains(type.getRequiredItem());
    }

    /**
     * Retourne le type de l’obstacle.
     *
     * @return le type d’obstacle
     */
    public ObstacleType getType() { return type; }

    /**
     * Retourne la position de l’obstacle dans le labyrinthe.
     *
     * @return la position de l’obstacle
     */
    public Position getPosition() { return position; }

    /**
     * Indique si l’obstacle a déjà été traversé par le joueur.
     *
     * @return true si l’obstacle est traversé, false sinon
     */
    public boolean isTraversed() { return traversed; }

    /**
     * Modifie l’état de traversée de l’obstacle.
     *
     * @param traversed true si l’obstacle est désormais traversé
     */
    public void setTraversed(boolean traversed) { this.traversed = traversed; }
}


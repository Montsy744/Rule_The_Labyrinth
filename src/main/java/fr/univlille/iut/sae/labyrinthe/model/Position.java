package fr.univlille.iut.sae.labyrinthe.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Représente une position 2D dans le labyrinthe avec des coordonnées entières x et y.
 * <p>
 * Cette classe est sérialisable pour permettre la sauvegarde et le chargement
 * d'états du joueur ou d'autres objets liés au labyrinthe.
 * </p>
 */
public class Position implements Serializable {
    private static final long serialVersionUID = 1L;
    private int x;
    private int y;

    /**
     * Construit une position avec les coordonnées spécifiées.
     *
     * @param x coordonnée en abscisse
     * @param y coordonnée en ordonnée
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Retourne la coordonnée en abscisse (x).
     *
     * @return la valeur de x
     */
    public int getX() {return this.x;}
    /**
     * Définit la coordonnée en abscisse (x).
     *
     * @param x nouvelle valeur de x
     */
    public void setX(int x) {this.x = x;}
    /**
     * Ajoute une valeur à la coordonnée x.
     *
     * @param value valeur à additionner à x (peut être négative)
     */
    public void addX(int value) {this.x += value;}

    /**
     * Retourne la coordonnée en ordonnée (y).
     *
     * @return la valeur de y
     */
    public int getY() {return this.y;}
    /**
     * Définit la coordonnée en ordonnée (y).
     *
     * @param y nouvelle valeur de y
     */
    public void setY(int y) {this.y = y;}
    /**
     * Ajoute une valeur à la coordonnée y.
     *
     * @param value valeur à additionner à y (peut être négative)
     */
    public void addY(int value) {this.y += value;}

    /**
     * Deux positions sont égales si leurs coordonnées x et y sont identiques.
     *
     * @param obj l'objet à comparer
     * @return {@code true} si obj est une Position avec mêmes coordonnées, sinon {@code false}
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false; 
        if (getClass() != obj.getClass()) return false;
        Position other = (Position) obj;
        return this.x == other.getX() && this.y == other.getY();
    }

    /**
     * Calcule le hash code basé sur les coordonnées x et y.
     *
     * @return le hash code de cette position
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "x :" + this.x + "| y :" + this.y;
    }
}

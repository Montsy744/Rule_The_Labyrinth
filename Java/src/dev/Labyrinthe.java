package dev;

public class Labyrinthe {
    private int largeur;
    private int hauteur;

    private Cellule[][] cellules;

    public Labyrinthe(int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;

        cellules = new Cellule[largeur][hauteur];
    }

    public int getLargeur() {
        return this.largeur;
    }

    public int getHauteur() {
        return this.hauteur;
    }

    public Cellule getCellule(int x, int y) {
        if (x < 0 || x >= largeur || y < 0 || y >= hauteur) {
            throw new IndexOutOfBoundsException("Coordonnées hors limites du labyrinthe.");
        }
        if (cellules[x][y] == null) {
            cellules[x][y] = new Cellule(x, y);
        }
        return this.cellules[x][y];
    }

    public Cellule[][] getCellules() {
        return this.cellules;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < hauteur; i++) {
            for(int y = 0; y < largeur; y++) {
                sb.append(this.getCellule(y, i).toString());
            }
            sb.append("\n");
        }

        return sb.toString(); 
    }
}
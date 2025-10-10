package main.java.fr.univlille.iut.sae.labyrinthe.model;

public class Position {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {return this.x;}
    public void setX(int x) {this.x = x;}
    public void addX(int value) {this.x += value;}

    public int getY() {return this.y;}
    public void setY(int y) {this.y = y;}
    public void addY(int value) {this.x += value;}
}

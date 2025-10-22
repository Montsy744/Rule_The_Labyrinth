package fr.univlille.iut.sae.labyrinthe.model;

import java.io.Serializable;

public class Position implements Serializable {
    private static final long serialVersionUID = 1L;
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
    public void addY(int value) {this.y += value;}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false; 
        if (getClass() != obj.getClass()) return false;
        Position other = (Position) obj;
        return this.x == other.getX() && this.y == other.getY();
    }

    @Override
    public String toString() {
        return "x :"+this.x+"| y :"+y;
    }
}

package main.java.fr.univlille.iut.sae.labyrinthe.model;

public enum Cell {

    // ici on a tous les id a 0 car on ne s'en sert pas pour tous les algos
    WALL("wall", 0),
    PATH("path", 0),
    START("start", 0),
    END("end", 0),
    OBSTACLE("obstacle", 0),
    ITEM("item", 0);

    private String type;
    private int id;

    Cell(String type,int id) {
        this.type = type;
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public int getId() {
        return this.id;
    }
    public void setId(int id) {
        this.id = id;
    }
}

package fr.univlille.iut.sae.labyrinthe.model;

public class Cellule {

    // Constantes pour les types
    public static final String WALL_TYPE = "wall";
    public static final String PATH_TYPE = "path";
    public static final String START_TYPE = "start";
    public static final String END_TYPE = "end";
    public static final String OBSTACLE_TYPE = "obstacle";
    public static final String ITEM_TYPE = "item";

    // Instances statiques
    public static final Cellule WALL = new Cellule(WALL_TYPE, 0);
    public static final Cellule PATH = new Cellule(PATH_TYPE, 0);
    public static final Cellule START = new Cellule(START_TYPE, 0);
    public static final Cellule END = new Cellule(END_TYPE, 0);
    public static final Cellule OBSTACLE = new Cellule(OBSTACLE_TYPE, 0);
    public static final Cellule ITEM = new Cellule(ITEM_TYPE, 0);

    private String type;
    private int id;

    public Cellule(String type, int id) {
        this.type = type;
        this.id = id;
    }

    public Cellule(String type) {
        this(type, 0);
    }

    public String getType() {
        return type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
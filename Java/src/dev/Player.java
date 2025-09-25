package dev;

import java.util.HashMap;

public class Player {

    private String name;
    private int health;

    //Pour connaitre sa position dans le labyrinthe
    private int x;
    private int y;
    private HashMap<String,Boolean> items;
    
    public Player(String name, int health) {
        this.name = name;
        this.health = health;
        this.items.put("hasHammer",Boolean.FALSE);
        
    }

    public String getName() {return name;}
    public int getHealth() {return health;}

    public void setHealth(int health) {this.health = health;}

    public void takeDamage(int damage) {
        this.setHealth(this.getHealth()-damage);
        if (this.getHealth() < 0) {
            this.setHealth(0);
        }
    }

    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    
}
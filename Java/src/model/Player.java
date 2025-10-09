package model;

import java.util.HashMap;

public class Player {
    private String username;
    private Position pos;
    private Progress prog;
    private HashMap<Step,Boolean> historique;

    public Player(String username) {
        this.username = username;
    }
    
    public String getUsername() {
        return this.username;
    }

    public Position getPos() {
        return pos;
    }

    public Progress getProg() {
        return prog;
    }

    public void seDeplacer(int x, int y) {
        this.getPos().setX(x);
        this.getPos().setY(y);
    }

    public HashMap<Step, Boolean> getHistorique() {
        return historique;
    }
}
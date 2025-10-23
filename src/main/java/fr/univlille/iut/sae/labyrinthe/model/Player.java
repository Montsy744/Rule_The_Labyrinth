package fr.univlille.iut.sae.labyrinthe.model;

import java.io.Serializable;
import java.util.HashMap;

public class Player implements Serializable{
    private String username;
    private Position pos;
    private Progress prog;
    private HashMap<Step,Boolean> historique;

    public Player(String username) {
        this.username = username;
        this.pos = new Position(0, 0);
        this.historique = new HashMap<>();
    }
    
    public String getUsername() {return this.username;}
    public int getX() {return this.pos.getX();}
    public int getY() {return this.pos.getY();}
    public Position getPos() {return pos;}
    public Progress getProg() {return prog;}

    public void seDeplacer(int x, int y) {
        this.getPos().setX(x);
        this.getPos().setY(y);
    }

    public void moveUp()   {this.pos.addY(-1);}
    public void moveDown() {this.pos.addY(1);}
    public void moveLeft() {this.pos.addX(-1);}
    public void moveRight(){this.pos.addX(1);}

    public HashMap<Step, Boolean> getHistorique() {
        return historique;
    }

    public Step getMaxEtape() {
        Step maxStep = Step.STEP1_EASY;
        if (this.getHistorique().isEmpty()) return maxStep;
        for (Step key : this.getHistorique().keySet()) {
            if (key.getStep() > maxStep.getStep()) {
                maxStep = key;
            } else if (key.getStep() == maxStep.getStep() && key.getDiff() > maxStep.getDiff()){
                maxStep = key;
            }
        }
        return maxStep;
    }
}
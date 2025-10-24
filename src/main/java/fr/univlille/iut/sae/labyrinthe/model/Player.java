package fr.univlille.iut.sae.labyrinthe.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;


/**
 * Représente un joueur dans le jeu du labyrinthe.
 * <p>
 * Chaque joueur possède un nom d'utilisateur, une position dans le labyrinthe,
 * une progression, ainsi qu’un historique des étapes franchies.
 * </p>
 */
public class Player implements Serializable{
    private String username;
    private Position pos;
    private Progress prog;
    private HashMap<Step,Boolean> historique;

    private Maze maze; // Référence au labyrinthe

    /**
     * Crée un joueur avec un nom d'utilisateur donné.
     * <p>
     * La position initiale est fixée à (0, 0) et l’historique est vide.
     * </p>
     *
     * @param username le nom du joueur
     */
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

    public void setMaze(Maze maze) {
        this.maze = maze;
    }

    /**
     * Permert de donner une nouvelle position au joueur
     * 
     * @param x position en x
     * @param y position en y
     */
    public void seDeplacer(int x, int y) {
        this.getPos().setX(x);
        this.getPos().setY(y);
        if (maze != null) {
            maze.notifyObservers(); // Notifier après déplacement
        }
    }

    public void moveUp()   {this.pos.addY(-1);}
    public void moveDown() {this.pos.addY(1);}
    public void moveLeft() {this.pos.addX(-1);}
    public void moveRight(){this.pos.addX(1);}

    public HashMap<Step, Boolean> getHistorique() {
        return historique;
    }
    /**
     * Donne l'étape la plus avancé auquel le joueur a jouer et gagné
     * 
     * @return Step
     */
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

    public void setHistorique(Map<Step, Boolean> historique) {
        // on accepte null, et on normalise en HashMap vide
        if (historique == null) {
            this.historique = new HashMap<>();
        } else if (historique instanceof HashMap) {
            this.historique = (HashMap<Step, Boolean>) historique;
        } else {
            this.historique = new HashMap<>(historique); // copie défensive
        }
    }
}
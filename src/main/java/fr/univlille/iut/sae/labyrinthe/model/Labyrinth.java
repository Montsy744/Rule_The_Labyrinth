package main.java.fr.univlille.iut.sae.labyrinthe.model;

import java.util.ArrayList;
import java.util.Random;
import java.util.Stack;

public class Labyrinth {
    private int percentWall;
    private int width;
    private int height;
    private Cell[][] grid;
    private boolean possible = false;
    private Position endPosition;
    private Player player;

    public Labyrinth(int percentWall, int width, int height, Player player) {
        this.percentWall = percentWall;
        this.width = width;
        this.height = height;
        this.player = player;
        this.grid = new Cell[height][width];
        this.endPosition = new Position(width-1,height-1); 
        // Possibilité de rendre la position de la fin random

        while(!possible) {
            this.initiateLabyrinth();
            this.addWalls();
            this.grid[player.getY()][player.getX()] = Cell.PATH;
            this.grid[endPosition.getY()][endPosition.getX()] = Cell.END;
            // TODO : Vérifier si le labyrinthe est possible
            possible = true;
        }
    }

    

    public Player getPlayer() {return player;}

    public Labyrinth(Step step, Player player) {
        this(step.getPercentWall(),step.getWidth(), step.getHeight(), player);
    }

    public Labyrinth(){}

    private void initiateLabyrinth() {
        for(int i = 0; i<this.height; i++) {
            for(int j = 0; j<this.width; j++) {
                this.grid[i][j] = Cell.PATH;
            }
        }
    }

    private void addWalls() {
        Random rdm = new Random();
        for(int i = 0; i<this.height; i++) {
            for(int j = 0; j<this.width; j++) {
                if(rdm.nextInt(100) < this.percentWall) {
                    this.grid[i][j] = Cell.WALL;
                }
            }
        }
    }

    public String toString() {
        String display = "";

        for(int i = 0; i<this.height; i++) {
            for(int j = 0; j<this.width; j++) {
                if(this.player.getX() == j && this.player.getY() == i) display = display + "🚶 ";
                else if(this.grid[i][j] == Cell.PATH) display = display + "□  ";
                else if(this.grid[i][j] == Cell.WALL) display = display + "■  ";
                else if(this.grid[i][j] == Cell.END) display = display + "🏁  ";
                else display = display + "P "; // P pour problème

            }
            display = display + "\n";
        }
        return display;
    }

    private boolean estPossible() {
        Stack<Position> pile = new Stack<>();
        Position p = new Position(player.getX(), player.getY());
        ArrayList<Position> dejavu = new ArrayList<>();
        dejavu.add(p);
        ArrayList<Position> voisins = new ArrayList<>();

        while(!pile.isEmpty()){
            p = pile.peek();
            if(this.grid[p.getY()][p.getX()] == Cell.END) {
                return true;
            }

            boolean nouveauVoisin = false;
            voisins.clear();
            voisins.add(new Position(p.getX()-1, p.getY()));
            voisins.add(new Position(p.getX()+1, p.getY()));
            voisins.add(new Position(p.getX(), p.getY()-1));
            voisins.add(new Position(p.getX(), p.getY()+1));

            for(Position v : voisins){
                if(v.getX() >= 0 && v.getX() < width &&
                   v.getY() >= 0 && v.getY() < height) &&
                   this.grid[v.getY()][v.getX()] == Cell.PATH &&

            }
        }
        return false;
    }

    public static void main(String[] args) {
        Player p = new Player("Bob");
        Labyrinth lab = new Labyrinth(Step.STEP1_EASY,p);
        System.out.println(lab);

        lab = new Labyrinth(Step.STEP1_MEDIUM,p);
        System.out.println(lab);

        lab = new Labyrinth(Step.STEP1_HARD,p);
        System.out.println(lab);
    }
}
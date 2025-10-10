package model;

import java.util.Random;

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
                if(this.player.getX() == j && this.player.getY() == i) display = display + "🚶";
                else if(this.grid[i][j] == Cell.PATH) display = display + "□ ";
                else if(this.grid[i][j] == Cell.WALL) display = display + "■ ";
                else if(this.grid[i][j] == Cell.END) display = display + "🏁 ";
                else display = display + "P "; // P pour problème

            }
            display = display + "\n";
        }
        return display;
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
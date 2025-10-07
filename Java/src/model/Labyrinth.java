package model;

import java.util.Random;

public class Labyrinth {
    private int percentWall;
    private int width;
    private int height;
    private Cell[][] grid;
    private boolean possible = false;

    public Labyrinth(int percentWall, int width, int height) {
        this.percentWall = percentWall;
        this.width = width;
        this.height = height;
        this.grid = new Cell[height][width];

        while(!possible) {
            this.initiateLabyrinth();
            this.addWalls();
            // TODO : Vérifier si le labyrinthe est possible
            possible = true;
        }
    }

    public Labyrinth(Step step) {
        this(step.getPercentWall(),step.getWidth(), step.getHeight());
    }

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
                if(this.grid[i][j] == Cell.WALL) display = display + "■ ";
                else display = display + "□ ";
            }
            display = display + "\n";
        }

        return display;
    }

    public static void main(String[] args) {
        Labyrinth lab = new Labyrinth(Step.STEP1_EASY);
        System.out.println(lab);

        lab = new Labyrinth(Step.STEP1_MEDIUM);
        System.out.println(lab);

        lab = new Labyrinth(Step.STEP1_HARD);
        System.out.println(lab);
    }
}
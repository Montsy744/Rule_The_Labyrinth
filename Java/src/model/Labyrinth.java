package model;

import java.util.Random;

public class Labyrinth {
    private int percentWall;
    private int width;
    private int heigth;
    private Cell grid[][];
    private boolean possible = false;

    public Labyrinth(int percentWall, int width, int heigth) {
        this.percentWall = percentWall;
        this.width = width;
        this.heigth = heigth;

        while(!possible) {
            initiateLabyrinth();
            addWalls();
            // TODO : Vérifier si le labyrinthe est possible
            possible = true;
        }
    }

    public Labyrinth(Step step) {
        this(step.getPercentWall(),step.getWidth(), step.getHeigth());
    }

    private void initiateLabyrinth() {
        for(int i = 0; i<this.heigth; i++) {
            for(int j = 0; j<this.width; j++) {
                this.grid[i][j] = Cell.PATH;
            }
        }
    }

    private void addWalls() {
        Random rdm = new Random();
        for(int i = 0; i<this.heigth; i++) {
            for(int j = 0; j<this.width; j++) {
                if(rdm.nextInt(100) < this.percentWall) {
                    this.grid[i][j] = Cell.WALL;
                }
            }
        }
    }

    public String toString() {
        String display = "";

        for(int i = 0; i<this.heigth; i++) {
            for(int j = 0; j<this.width; j++) {
                if(this.grid[i][j] == Cell.WALL) display = display + "■";
                else display = display + "□";
            }
            display = display + "\n";
        }

        return display;
    }


}
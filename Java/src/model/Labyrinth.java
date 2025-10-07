package model;

import java.util.Random;
import java.util.random.*;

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
        }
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
                if(rdm.nextInt(100)+1 > this.percentWall) {
                    this.grid[i][j] = Cell.PATH;
                }
            }
        }
    }
}
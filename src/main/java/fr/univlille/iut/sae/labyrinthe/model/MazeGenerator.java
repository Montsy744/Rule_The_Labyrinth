package main.java.fr.univlille.iut.sae.labyrinthe.model;

import java.util.Random;

public interface MazeGenerator {

    // RANDOM
    // Code de labyrinthe random

    private static Cell[][] initiateLabyrinth(int width, int height) {
        Cell[][] grid = new Cell[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = Cell.PATH;
            }
        }

        return grid;
    }

    public static Cell[][] addWallsAlea(int width, int height, int percentWall) {

        Cell[][] grid = new Cell[height][width];
        try {
            grid = initiateLabyrinth(width, height);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Random rdm = new Random();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (rdm.nextInt(100) < percentWall) {
                    grid[i][j] = Cell.WALL;
                }
            }
        }

        return grid;
    }

    // PATH MERGING
    // Code de labyrinthe par fusion de chemins

    public static Cell[][] generateByPathMerging(int width, int height) {
        Cell[][] grid = new Cell[height * 2 + 1][width * 2 + 1];
        try {
            grid = initiateLabyrinth(width, height);
            // Créer des murs autour du labyrinthe
            grid = addWallsPathMerging(width * 2 + 1, height * 2 + 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return grid;
    }

    public static Cell[][] addWallsPathMerging(int width, int height) {
        Cell[][] grid = new Cell[height][width];
        int id = 1;
        for(int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if(i%2 != 0){
                    grid[i][j] = Cell.WALL;
                } else if(j%2 != 0){
                    grid[i][j] = Cell.WALL;
                } else {
                    grid[i][j] = Cell.PATH;
                    grid[i][j].setId(id);
                    id ++;
                }

            }
        }
        return grid;
    }

}

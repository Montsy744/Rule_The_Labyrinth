package main.java.fr.univlille.iut.sae.labyrinthe.model;

import java.util.ArrayList;
import java.util.Random;

public class MazeGenerator {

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
        int h = height * 2 + 1;
        int w = width * 2 + 1;
        Cell[][] grid = new Cell[h][w];
        try {
            grid = initiateLabyrinth(w , h);
            // Créer des murs autour du labyrinthe
            grid = addWallsPathMerging(w, h);
            // Récupérer tout les mur et les mélanger aléatoirement
            ArrayList<Cell> listWall = getAllWalls(grid);
            listWall = shuffleWalls(listWall);
            // Récupérer le nombre de chemin qui sont dans la labyrinthe grace a l'id le plus élevée
            int nbChemin = grid[h-1][w-1].getId();
            // Boucle principale de la création du lab
            while(nbChemin > 1) {
                
            }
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

    public static ArrayList<Cell> getAllWalls(Cell[][] grid) {
        ArrayList<Cell> listWall = new ArrayList<>();
        for(int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if(grid[i][j] == Cell.WALL){
                    listWall.add(grid[i][j]);
                }
            }
        }
        return listWall;
    }

    public static ArrayList<Cell> shuffleWalls(ArrayList<Cell> listWall) {
        ArrayList<Cell> listShuffle = new ArrayList<Cell>();
        Random r = new Random();
        int l = listWall.size(); 
        int id;
        for(int i = 0; i < l; i++) {
            id = r.nextInt(listWall.size());
            listShuffle.add(listWall.get(id)); 
            listWall.remove(id);
        }

        return listShuffle;
    }

}

package fr.univlille.iut.sae.labyrinthe.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Stack;

import javax.swing.text.Position;

import javafx.scene.control.Cell;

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

        int compt = 0;
        int x, y;
        Cell mur;

        try {
            grid = initiateLabyrinth(w, h);
            // Créer des murs autour du labyrinthe
            grid = addWallsPathMerging(w, h);
            // Récupérer tout les mur et les mélanger aléatoirement
            ArrayList<Object> temp = getAllWalls(grid);
            ArrayList<Cell<T>> listWall = (ArrayList<Cell>) temp.get(0);
            listWall = shuffleWalls(listWall);

            HashMap<Cell, Position> walls = (HashMap<Cell, Position>) temp.get(1);
            // Récupérer le nombre de chemin qui sont dans la labyrinthe grace a l'id le
            // plus élevée
            int nbChemin = grid[h - 1][w - 1].getId();
            // Boucle principale de la création du lab

            while (nbChemin > 1) {
                mur = listWall.get(compt);
                x = walls.get(mur).getX();
                y = walls.get(mur).getY();

                if (grid[y][x + 1].getType().equals(Cell.PATH.getType())
                        && grid[y][x - 1].getType() == Cell.PATH.getType()) {
                    if (grid[y][x + 1].getId() != grid[y][x - 1].getId()) {
                        grid[y][x] = Cell.PATH;
                        grid[y][x].setId(grid[y][x + 1].getId());
                        fusionChemin(grid, grid[y][x - 1].getId(), grid[y][x + 1].getId(), new Position(x, y));
                        nbChemin = nbChemin - 1;
                    }
                    listWall.remove(mur);
                } else if (grid[y - 1][x].getType().equals(Cell.PATH.getType())
                        && grid[y - 1][x].getType() == Cell.PATH.getType()) {
                    if (grid[y + 1][x].getId() != grid[y - 1][x].getId()) {
                        grid[y][x] = Cell.PATH;
                        grid[y][x].setId(grid[y + 1][x].getId());
                        fusionChemin(grid, grid[y - 1][x].getId(), grid[y + 1][x].getId(), new Position(x, y));
                        nbChemin = nbChemin - 1;
                    }
                    listWall.remove(mur);
                } else {
                    listWall.remove(mur);
                }

                compt++;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return grid;
    }

    public static Cell[][] addWallsPathMerging(int width, int height) {
        Cell[][] grid = new Cell[height][width];
        int id = 1;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i % 2 != 0) {
                    grid[i][j] = Cell.WALL;
                } else if (j % 2 != 0) {
                    grid[i][j] = Cell.WALL;
                } else {
                    grid[i][j] = Cell.PATH;
                    grid[i][j].setId(id);
                    id++;
                }

            }
        }
        return grid;
    }

    public static ArrayList<Object> getAllWalls(Cell[][] grid) {
        ArrayList<Object> temp = new ArrayList<Object>();

        HashMap<Cell, Position> map = new HashMap<Cell, Position>();
        ArrayList<Cell> listWall = new ArrayList<Cell>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == Cell.WALL
                        && i != 0
                        && i != grid.length - 1
                        && j != 0
                        && j != grid[0].length - 1) {
                    listWall.add(grid[i][j]);
                    map.put(grid[i][j], new Position(j, i));
                }
            }
        }
        temp.add(listWall);
        temp.add(map);

        return temp;
    }

    public static ArrayList<Cell> shuffleWalls(ArrayList<Cell> listWall) {
        ArrayList<Cell> listShuffle = new ArrayList<Cell>();
        Random r = new Random();
        int l = listWall.size();
        int id;
        for (int i = 0; i < l; i++) {
            id = r.nextInt(listWall.size());
            listShuffle.add(listWall.get(id));
            listWall.remove(id);
        }

        return listShuffle;
    }

    private static void fusionChemin(Cell[][] grid, int oldVal, int newVal, Position pos) {
        Stack<Position> pile = new Stack<Position>();
        ArrayList<Position> neighborhood = new  ArrayList<Position>();
        pile.push(pos);
        while (!pile.isEmpty()) {
            p = pile.peek();
            boolean newNeighbor = false;

            neighborhood.clear();
            neighborhood.add(new Position(p.getX() - 1, p.getY()));
            neighborhood.add(new Position(p.getX() + 1, p.getY()));
            neighborhood.add(new Position(p.getX(), p.getY() - 1));
            neighborhood.add(new Position(p.getX(), p.getY() + 1));

            for (Position neighbor : neighborhood) {
                int x = neighbor.getX();
                int y = neighbor.getY();

                if(x >= 0 && x < grid[0].length &&
                    y >= 0 && y < grid.length &&
                    grid[y][x].getId() == oldVal) {
                        grid[y][x].setId(newVal);
                        pile.push(neighbor);
                        newNeighbor = true;
                }
            }

            if(!newNeighbor) {
                    pile.pop();
                }
        }
    }

}

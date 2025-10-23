package fr.univlille.iut.sae.labyrinthe.model;

import java.util.*;


public class MazeGenerator {

    // RANDOM
    // Code de labyrinthe random

    private static Cellule[][] initiateMaze(int width, int height) {
        Cellule[][] grid = new Cellule[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = new Cellule(Cellule.PATH_TYPE);
            }
        }

        return grid;
    }

    public static Cellule[][] addWallsAlea(int width, int height, int percentWall) {

        Cellule[][] grid = new Cellule[height][width];
        try {
            grid = initiateMaze(width, height);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Random rdm = new Random();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (rdm.nextInt(100) < percentWall) {
                    grid[i][j] = new Cellule(Cellule.WALL_TYPE);
                }
            }
        }

        Cellule[][] grid2 = wallContour(grid);

        return grid2;
    }

    public static Cellule[][] wallContour(Cellule[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            grid[i][0] = new Cellule(Cellule.WALL_TYPE);
            grid[i][grid[0].length - 1] = new Cellule(Cellule.WALL_TYPE);
        }
        for (int j = 0; j < grid[0].length; j++) {

            grid[0][j] = new Cellule(Cellule.WALL_TYPE);
            grid[grid.length-1][j] = new Cellule(Cellule.WALL_TYPE);
        }

        return grid;
    }

    // PATH MERGING
    // Code de labyrinthe par fusion de chemins

    public static Cellule[][] generateByPathMerging(int w, int h) {

        Cellule[][] grid = new Cellule[h][w];

        int x, y;
        Position mur;

        try {
            Cellule[][] tempGrid = initiateMaze(w, h);
            // Créer des murs autour du labyrinthe
            grid = addWallsPathMerging(tempGrid,w, h);
            // Récupérer tout les mur et les mélanger aléatoirement
            ArrayList<Position> listWall = getAllWalls(grid);

            // Vérifier qu'il y a des murs à traiter
            if (listWall.isEmpty()) {
                System.out.println("Aucun mur trouvé !");
                return grid;
            }

            listWall = shuffleWalls(listWall);
            // Récupérer le nombre de chemin qui sont dans la labyrinthe grace a l'id le
            // plus élevée
            int nbChemin = countUniquePathIds(grid);
            // Boucle principale de la création du lab

            /*grid = wallContour(grid);*/

            while (nbChemin > 1) {
                mur = listWall.get(0);
                x = mur.getX();
                y = mur.getY();

                if (grid[y][x + 1].getType().equals(Cellule.PATH_TYPE)
                        && grid[y][x - 1].getType().equals(Cellule.PATH_TYPE)) {
                    if (grid[y][x + 1].getId() != grid[y][x - 1].getId()) {
                        grid[y][x] = new Cellule(Cellule.PATH_TYPE);
                        grid[y][x].setId(grid[y][x + 1].getId());
                        fusionChemin(grid,
                                grid[y][x - 1].getId(),
                                grid[y][x + 1].getId(),
                                new Position(x, y));
                        nbChemin = nbChemin - 1;
                    }
                    listWall.remove(mur);
                } else if (grid[y - 1][x].getType().equals(Cellule.PATH_TYPE)
                        && grid[y + 1][x].getType().equals(Cellule.PATH_TYPE)) {
                    if (grid[y + 1][x].getId() != grid[y - 1][x].getId()) {
                        grid[y][x] = new Cellule(Cellule.PATH_TYPE);
                        grid[y][x].setId(grid[y + 1][x].getId());
                        fusionChemin(grid,
                                grid[y - 1][x].getId(),
                                grid[y + 1][x].getId(),
                                new Position(x, y));
                        nbChemin = nbChemin - 1;
                    }
                    listWall.remove(mur);
                } else {
                    listWall.remove(mur);
                }

                nbChemin = countUniquePathIds(grid);
            }
            System.out.println(nbChemin);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        return grid;

    }

    public static Cellule[][] addWallsPathMerging(Cellule[][] grid, int width, int height) {
        int idx = 1;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {

                if (i % 2 == 0) {
                    grid[i][j] = new Cellule(Cellule.WALL_TYPE);
                } else if (j % 2 == 0) {
                    grid[i][j] = new Cellule(Cellule.WALL_TYPE);
                }

                else {
                    grid[i][j].setId(idx);
                    idx++;
                }
            }
        }
        return grid;
    }

    public static ArrayList<Position> getAllWalls(Cellule[][] grid) {
        ArrayList<Position> listWallPositions = new ArrayList<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].getType().equals(Cellule.WALL_TYPE)
                        && i != 0 && i != grid.length - 1
                        && j != 0 && j != grid[0].length - 1) {
                    Position pos = new Position(j, i);
                    listWallPositions.add(pos);

                }
            }
        }


        return listWallPositions;
    }

    public static ArrayList<Position> shuffleWalls(ArrayList<Position> listWall) {
        ArrayList<Position> listShuffle = new ArrayList<Position>();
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

    private static int countUniquePathIds(Cellule[][] grid) {
        HashSet<Integer> ids = new HashSet<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].getType().equals(Cellule.PATH_TYPE)) {
                    ids.add(grid[i][j].getId());
                }
            }
        }
        return ids.size();
    }

    private static void fusionChemin(Cellule[][] grid, int oldVal, int newVal, Position pos) {
        Stack<Position> pile = new Stack<Position>();
        Position p;
        ArrayList<Position> neighborhood = new ArrayList<Position>();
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

                if (x >= 0 && x < grid[0].length &&
                        y >= 0 && y < grid.length &&
                        grid[y][x].getId() == oldVal) {
                    grid[y][x].setId(newVal);
                    pile.push(neighbor);
                    newNeighbor = true;
                }
            }

            if (!newNeighbor) {
                pile.pop();
            }
        }
    }

    public static Cellule[][] gerePercentWall(Cellule[][] grid, ArrayList<Position> lWall, int percentWall) {
        Random r = new Random();
        int nbWallWant = (percentWall*lWall.size())/100;
        int idx, x, y;

        while(lWall.size() > nbWallWant){
            idx = r.nextInt(lWall.size());
            x = lWall.get(idx).getX();
            y = lWall.get(idx).getY();

            grid[y][x] = new Cellule(Cellule.PATH_TYPE);
            lWall.remove(idx);
        }
        
        return grid;
    }


}

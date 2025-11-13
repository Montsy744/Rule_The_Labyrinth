package fr.univlille.iut.sae.labyrinthe.model;

import java.util.*;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.CelluleFactory;

/**
 * Classe utilitaire pour générer des labyrinthes de manière aléatoire ou par fusion de chemins.
 */
public class MazeGenerator {

    /**
     * Initialise une grille vide de cellules de type chemin.
     *
     * @param width  largeur de la grille
     * @param height hauteur de la grille
     * @return grille initialisée avec des cellules de type chemin
     */
    private static Cellule[][] initiateMaze(int width, int height) {
        Cellule[][] grid = new Cellule[height][width];
        int id = 1;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = CelluleFactory.createPath(id);
                id ++;
            }
        }
        return grid;
    }

    /**
     * Génère un labyrinthe aléatoire avec un pourcentage de murs donné.
     *
     * @param width        largeur du labyrinthe
     * @param height       hauteur du labyrinthe
     * @param percentWall  pourcentage de cellules à convertir en murs
     * @return grille du labyrinthe avec murs aléatoires
     */
    public static Cellule[][] addWallsAlea(int width, int height, int percentWall) {
        Cellule[][] grid = initiateMaze(width, height);
        Random rdm = new Random();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (rdm.nextInt(100) < percentWall) {
                    grid[i][j] = CelluleFactory.createWall(0);
                }
            }
        }
        return wallContour(grid);
    }

    /**
     * Ajoute un contour de murs autour de la grille.
     *
     * @param grid grille à modifier
     * @return grille avec contour de murs
     */
    public static Cellule[][] wallContour(Cellule[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            grid[i][0] = CelluleFactory.createWall(0);
            grid[i][grid[0].length - 1] = CelluleFactory.createWall(0);
        }
        for (int j = 0; j < grid[0].length; j++) {
            grid[0][j] = CelluleFactory.createWall(0);
            grid[grid.length - 1][j] = CelluleFactory.createWall(0);
        }
        return grid;
    }

    /**
     * Génère un labyrinthe par fusion de chemins.
     *
     * @param w largeur du labyrinthe
     * @param h hauteur du labyrinthe
     * @return grille du labyrinthe généré
     */
    public static Cellule[][] generateByPathMerging(int w, int h) {
        Cellule[][] grid = new Cellule[h][w];
        try {
            Cellule[][] tempGrid = initiateMaze(w, h);
            grid = addWallsPathMerging(tempGrid, w, h);
            ArrayList<Position> listWall = shuffleWalls(getAllWalls(grid));
            int nbChemin = countUniquePathIds(grid);

            while (nbChemin > 1 && !listWall.isEmpty()) {
                Position mur = listWall.remove(0);
                int x = mur.getX();
                int y = mur.getY();

                if (x > 0 && x < grid[0].length - 1
                        && grid[y][x + 1].getType().equals(Cellule.PATH_TYPE)
                        && grid[y][x - 1].getType().equals(Cellule.PATH_TYPE)
                        && isSameIDWidth(grid, x, y)) {
                    int oldId = grid[y][x - 1].getId();
                    int newId = grid[y][x + 1].getId();

                    grid[y][x] = CelluleFactory.createPath(newId);

                    fusionChemin(grid, oldId, newId, mur);
                    nbChemin--;
                } else if ( y > 0 && y < grid.length - 1
                        && grid[y - 1][x].getType().equals(Cellule.PATH_TYPE)
                        && grid[y + 1][x].getType().equals(Cellule.PATH_TYPE)
                        && isSameIDHeight(grid, x, y)) {
                    
                    int oldId = grid[y - 1][x].getId();
                    int newId = grid[y + 1][x].getId();
                    
                    grid[y][x] = CelluleFactory.createPath(newId);

                    fusionChemin(grid, oldId, newId, mur);
                    nbChemin--;
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return grid;
    }

    /**
     * Vérifie si les cellules situées au-dessus et en dessous de la cellule donnée
     * ont des identifiants différents.
     *
     * @param grid la grille de cellules
     * @param x la position en colonne de la cellule
     * @param y la position en ligne de la cellule
     * @return true si les cellules au-dessus et en dessous ont des IDs différents, false sinon
     */
    public static boolean isSameIDHeight(Cellule[][] grid, int x, int y) {
        if (y <= 0 || y >= grid.length - 1) return false;
        return grid[y + 1][x].getId() != grid[y - 1][x].getId();
    }

    /**
     * Vérifie si les cellules situées à gauche et à droite de la cellule donnée
     * ont des identifiants différents.
     *
     * @param grid la grille de cellules
     * @param x la position en colonne de la cellule
     * @param y la position en ligne de la cellule
     * @return true si les cellules à gauche et à droite ont des IDs différents, false sinon
     */
    public static boolean isSameIDWidth(Cellule[][] grid, int x, int y) {
        if (x <= 0 || x >= grid[0].length - 1) return false;
        return grid[y][x + 1].getId() != grid[y][x - 1].getId();
    }

    /**
     * Ajoute des murs en damier et initialise les identifiants des chemins.
     *
     * @param grid   grille à modifier
     * @param width  largeur de la grille
     * @param height hauteur de la grille
     * @return grille modifiée
     */
    public static Cellule[][] addWallsPathMerging(Cellule[][] grid, int width, int height) {
        int idx = 1;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i % 2 == 0 || j % 2 == 0) {
                    grid[i][j] = CelluleFactory.createWall(0);
                } else {
                    grid[i][j] = CelluleFactory.createPath(idx++);
                }
            }
        }
        return grid;
    }

    /**
     * Récupère toutes les positions de murs internes dans la grille.
     *
     * @param grid grille à analyser
     * @return liste des positions de murs
     */
    public static ArrayList<Position> getAllWalls(Cellule[][] grid) {
        ArrayList<Position> listWallPositions = new ArrayList<>();
        for (int i = 1; i < grid.length - 1; i++) {
            for (int j = 1; j < grid[i].length - 1; j++) {
                if (grid[i][j].getType().equals(Cellule.WALL_TYPE)) {
                    listWallPositions.add(new Position(j, i));
                }
            }
        }
        return listWallPositions;
    }

    /**
     * Mélange aléatoirement une liste de positions de murs.
     *
     * @param listWall liste de murs à mélanger
     * @return nouvelle liste mélangée
     */
    public static ArrayList<Position> shuffleWalls(ArrayList<Position> listWall) {
        ArrayList<Position> listShuffle = new ArrayList<>();
        Random r = new Random();
        while (!listWall.isEmpty()) {
            int id = r.nextInt(listWall.size());
            listShuffle.add(listWall.remove(id));
        }
        return listShuffle;
    }

    /**
     * Compte le nombre d'identifiants de chemins uniques dans la grille.
     *
     * @param grid grille à analyser
     * @return nombre d'identifiants uniques
     */
    private static int countUniquePathIds(Cellule[][] grid) {
        HashSet<Integer> ids = new HashSet<>();
        for (Cellule[] row : grid) {
            for (Cellule cell : row) {
                if (cell.getType().equals(Cellule.PATH_TYPE)) {
                    ids.add(cell.getId());
                }
            }
        }
        return ids.size();
    }

    /**
     * Fusionne deux chemins en mettant à jour les identifiants dans la grille.
     *
     * @param grid   grille à modifier
     * @param oldVal identifiant à remplacer
     * @param newVal nouvel identifiant
     * @param pos    position de départ
     */
    private static void fusionChemin(Cellule[][] grid, int oldVal, int newVal, Position pos) {
        Stack<Position> pile = new Stack<>();
        pile.push(pos);
        while (!pile.isEmpty()) {
            Position p = pile.pop();
            ArrayList<Position> neighbors = getNeighborhood(p);
            for (Position neighbor : neighbors) {
                int x = neighbor.getX();
                int y = neighbor.getY();
                if (isInBound(grid, p) && grid[y][x].getId() == oldVal) {
                    grid[y][x] = CelluleFactory.createPath(newVal);
                    pile.push(neighbor);
                }
            }
        }
    }


    /**
     * Donne la liste des positions voisine a une position donnée.
     *
     * @param p position de base
     * @return ArrayList des neighbors
     */
    private static ArrayList<Position> getNeighborhood(Position p) {
        ArrayList<Position> neighbors = new ArrayList<>();
        neighbors.add(new Position(p.getX() - 1, p.getY()));
        neighbors.add(new Position(p.getX() + 1, p.getY()));
        neighbors.add(new Position(p.getX(), p.getY() - 1));
        neighbors.add(new Position(p.getX(), p.getY() + 1));
        return neighbors;
    }

    /**
     * Dit si une position est dans la grille ou non
     *
     * @param grid        grille du labyrinthe
     * @param p           position donnée
     * @return boolean 
     */
    private static boolean isInBound(Cellule[][] grid, Position p) {
        return p.getX() >= 0 && p.getX() < grid[0].length &&
                p.getY() >= 0 && p.getY() < grid.length;
    }

    /**
     * Réduit le nombre de murs dans la grille selon un pourcentage donné.
     *
     * @param grid        grille à modifier
     * @param lWall       liste des positions de murs
     * @param percentWall pourcentage de murs souhaité
     * @return grille modifiée
     */
    public static Cellule[][] gerePercentWall(Cellule[][] grid, ArrayList<Position> lWall, int percentWall) {
        Random r = new Random();
        int nbWallWant = (percentWall*lWall.size())/100;
        int idx, x, y;

        while(lWall.size() > nbWallWant){
            idx = r.nextInt(lWall.size());
            x = lWall.get(idx).getX();
            y = lWall.get(idx).getY();

            grid[y][x] = CelluleFactory.createPath(0);
            lWall.remove(idx);
        }
        
        return grid;
    }


}

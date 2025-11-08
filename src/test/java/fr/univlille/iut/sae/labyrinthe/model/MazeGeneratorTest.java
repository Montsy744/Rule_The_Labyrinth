package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.Test;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;

import static org.junit.jupiter.api.Assertions.*;

class MazeGeneratorTest {

    @Test
    public void test_add_walls_alea() {
        Cellule[][] grid = MazeGenerator.addWallsAlea(10, 10, 30);
        assertNotNull(grid);
        assertEquals(10, grid.length);
        assertEquals(10, grid[0].length);
    }

    @Test
    public void test_wall_contour() {
        Cellule[][] grid = MazeGenerator.addWallsAlea(10, 10, 0);
        grid = MazeGenerator.wallContour(grid);

        // Vérifie que les bords sont bien des murs
        for (int i = 0; i < grid.length; i++) {
            assertEquals(Cellule.WALL_TYPE, grid[i][0].getType());
            assertEquals(Cellule.WALL_TYPE, grid[i][grid[0].length - 1].getType());
        }
        for (int j = 0; j < grid[0].length; j++) {
            assertEquals(Cellule.WALL_TYPE, grid[0][j].getType());
            assertEquals(Cellule.WALL_TYPE, grid[grid.length - 1][j].getType());
        }
    }

    @Test
    public void test_generate_by_path_merging() {
        Cellule[][] grid = MazeGenerator.generateByPathMerging(10, 10);
        assertNotNull(grid);
        assertEquals(10, grid.length);
        assertEquals(10, grid[0].length);
    }

    @Test
    public void testPercentAdjust(){
        int w = 21, h = 21, target = 30;
        Cellule[][] grid = MazeGenerator.generateByPathMerging(w, h);
        var allWalls = MazeGenerator.getAllWalls(grid);
        grid = MazeGenerator.gerePercentWall(grid, allWalls, target);

        int walls = 0;
        for(int y=0; y<h; y++){
            for(int x=0; x<w; x++){
                if(Cellule.WALL_TYPE.equals(grid[y][x].getType())) walls++;
            }
        }
        double ratio = walls / (double) (w*h);
        double expected = target / 100.0;

        assertTrue(Math.abs(ratio - expected) <= 0.15, "ratio=" + ratio + " expected≃" + expected);
    }

    @Test
    public void testPercentInner(){
        int w = 30, h = 30, target = 40;
        Cellule[][] grid = MazeGenerator.addWallsAlea(w, h, target);

        int innerWalls = 0;
        int innerCells = (w - 2) * (h - 2);
        for(int y=1; y<h-1; y++){
            for(int x=1; x<w-1; x++){
                if(Cellule.WALL_TYPE.equals(grid[y][x].getType())) innerWalls++;
            }
        }
        double ratio = innerWalls / (double) innerCells;
        double expected = target / 100.0;

        assertTrue(Math.abs(ratio - expected) <= 0.10, "inner ratio=" + ratio + "expected≃" + expected);
    }
}
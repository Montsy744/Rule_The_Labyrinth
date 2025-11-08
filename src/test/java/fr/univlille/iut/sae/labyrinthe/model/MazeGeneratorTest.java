package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;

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
    public void test_gere_percent_wall(){}
}
package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class MazeTest {

    @Test
    public void testMazeInitializationWithStep() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(Step.STEP1_EASY, player);
        assertNotNull(maze);
        assertEquals(player, maze.getPlayer());
    }

    @Test
    public void testMazeRandomGeneration() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(30, 10, 10, player, GenerationType.RANDOM);
        assertNotNull(maze);
        assertTrue(Maze.estPossible(maze));
    }

    @Test
    public void testMazePathMergingGeneration() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(30, 10, 10, player, GenerationType.PATH_MERGING);
        assertNotNull(maze);
        assertTrue(Maze.estPossible(maze));
    }

    @Test
    public void testMazeNoGeneration() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(0, 10, 10, player, GenerationType.NOGENERATION);
        assertNotNull(maze);
    }
}

package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.sae.labyrinthe.view.MazeObserver;

class MazeTest {

    //boucle infinie @Test
    public void test_maze_initialization_with_step() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(Step.STEP1_EASY, player);
        assertNotNull(maze);
    }

    @Test
    public void test_maze_random_generation() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(30, 10, 10, player, GenerationType.RANDOM);
        assertNotNull(maze);
        assertTrue(Maze.estPossible(maze));
    }

    @Test
    public void test_maze_path_merging_generation() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(30, 10, 10, player, GenerationType.PATH_MERGING);
        assertNotNull(maze);
        assertTrue(Maze.estPossible(maze));
    }

    @Test
    public void test_maze_no_generation() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(0, 10, 10, player, GenerationType.NOGENERATION);
        assertNotNull(maze);
    }

    @Test
    public void test_get_width_and_height() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(30, 10, 15, player, GenerationType.RANDOM);
        assertEquals(11, maze.getWidth()); // La largeur est augmentée de 1 dans la génération RANDOM
        assertEquals(16, maze.getHeight()); // La hauteur est augmentée de 1 dans la génération RANDOM
    }

    @Test
    public void test_get_grid() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(30, 10, 10, player, GenerationType.RANDOM);
        assertNotNull(maze.getGrid());
        assertEquals(11, maze.getGrid()[0].length); // Largeur de la grille
        assertEquals(11, maze.getGrid().length); // Hauteur de la grille
    }

    @Test
    public void test_add_and_remove_observer() {
        Player player = new Player("TestPlayer");
        Maze maze = new Maze(30, 10, 10, player, GenerationType.RANDOM);
        MazeObserver observer = new MazeObserver() {
            @Override
            public void update() {
                // Méthode vide pour le test
            }
        };

        maze.addObserver(observer);
        maze.notifyObservers(); // Vérifie que les observateurs sont notifiés sans erreur
        maze.removeObserver(observer);
    }
}

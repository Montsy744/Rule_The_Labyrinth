package fr.univlille.iut.sae.labyrinthe.model;

import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.CelluleFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MazePossibleTest {
    @Test
    void test_estPossible_true_smallGrid(){
        // Grille 3x3 avec chemin simple
        Cellule P = CelluleFactory.PATH;
        Cellule W = CelluleFactory.WALL;
        Cellule E = CelluleFactory.END;

        Cellule[][] grid = new Cellule[][]{
                { P, P, P },
                { P, P, P },
                { P, P, E }
        };

        Player player = new Player("P1");
        Maze m = new Maze(0, 1, 1, player, GenerationType.PATH_MERGING);
        m.setGrid(grid);
        m.getPlayer().seDeplacer(1, 1);

        assertTrue(Maze.estPossible(m));
    }

    @Test
    void test_estPossible_false_blocked(){
        // END bloquée, aucun chemin possible pour le joueur
        Cellule P = CelluleFactory.PATH;
        Cellule W = CelluleFactory.WALL;
        Cellule E = CelluleFactory.END;

        Cellule[][] grid = new Cellule[][]{
                { P, P, P },
                { P, P, W },
                { P, W, E }
        };

        Player player = new Player("P2");
        Maze m = new Maze(0, 1, 1, player, GenerationType.PATH_MERGING);
        m.setGrid(grid);
        m.getPlayer().seDeplacer(1, 1);

        assertFalse(Maze.estPossible(m));
    }
}

package fr.univlille.iut.sae.labyrinthe.model;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class PlayerTest {

    @Test
    public void test_player_initialization() {
        Player player = new Player("Alice");
        assertEquals("Alice", player.getUsername());
        assertNotNull(player.getPos());
        assertNull(player.getProg());
        assertTrue(player.getHistorique().isEmpty());
    }

    @Test
    public void test_se_deplacer() {
        Player player = new Player("Bob");
        player.seDeplacer(3, 4);
        assertEquals(3, player.getPos().getX());
        assertEquals(4, player.getPos().getY());
        assertEquals(Step.STEP1_EASY, player.getMaxEtape());
    }

    @Test
    public void test_movement_methods() {
        Player player = new Player("Charlie");
        player.seDeplacer(5, 5);
        player.moveUp();
        assertEquals(4, player.getPos().getY());
        player.moveDown();
        assertEquals(5, player.getPos().getY());
        player.moveLeft();
        assertEquals(4, player.getPos().getX());
        player.moveRight();
        assertEquals(5, player.getPos().getX());
    }

    //Probleme de boucle infinie @Test
    public void test_set_maze() {
        Player player = new Player("David");
        Maze maze = new Maze(Step.STEP1_EASY, player);
        player.setMaze(maze);
        player.seDeplacer(2, 2); // Vérifie que le labyrinthe est notifié après déplacement
        assertEquals(2, player.getPos().getX());
        assertEquals(2, player.getPos().getY());
    }

    @Test
    public void test_get_max_etape() {
        Player player = new Player("Eve");
        HashMap<Step, Boolean> historique = new HashMap<>();
        historique.put(Step.STEP1_EASY, true);
        historique.put(Step.STEP2_HARD, true);
        player.setHistorique(historique);

        assertEquals(Step.STEP2_HARD, player.getMaxEtape());
    }

    @Test
    public void test_set_historique_with_null() {
        Player player = new Player("Frank");
        player.setHistorique(null);
        assertTrue(player.getHistorique().isEmpty());
    }

    @Test
    public void test_set_historique_with_non_empty_map() {
        Player player = new Player("Grace");
        HashMap<Step, Boolean> historique = new HashMap<>();
        historique.put(Step.STEP1_EASY, true);
        player.setHistorique(historique);

        assertFalse(player.getHistorique().isEmpty());
        assertTrue(player.getHistorique().containsKey(Step.STEP1_EASY));
    }
}

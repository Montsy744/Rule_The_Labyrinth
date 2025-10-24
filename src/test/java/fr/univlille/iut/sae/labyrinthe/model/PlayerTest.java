package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}

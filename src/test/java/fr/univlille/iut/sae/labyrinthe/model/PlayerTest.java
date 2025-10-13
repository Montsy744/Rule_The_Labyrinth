package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    public void testPlayerInitialization() {
        Player player = new Player("Alice");
        assertEquals("Alice", player.getUsername());
        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
        assertNotNull(player.getPos());
        assertNull(player.getProg());
        assertNull(player.getHistorique());
    }

    @Test
    public void testSeDeplacer() {
        Player player = new Player("Bob");
        player.seDeplacer(3, 4);
        assertEquals(3, player.getX());
        assertEquals(4, player.getY());
    }

    @Test
    public void testMovementMethods() {
        Player player = new Player("Charlie");
        player.seDeplacer(5, 5);
        player.moveUp();
        assertEquals(4, player.getY());
        player.moveDown();
        assertEquals(5, player.getY());
        player.moveLeft();
        assertEquals(4, player.getX());
        player.moveRight();
        assertEquals(5, player.getX());
    }
}

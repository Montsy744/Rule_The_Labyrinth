package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class PositionTest {

    @Test
    public void test_position_initialization() {
        Position pos = new Position(5, 5);
        assertEquals(5, pos.getX());
        assertEquals(5, pos.getY());
    }

    @Test
    public void test_addX() {
        Position pos = new Position(2, 3);
        pos.addX(4);
        assertEquals(6, pos.getX());
        assertEquals(3, pos.getY());
    }

    @Test
    public void test_addY() {
        Position pos = new Position(2, 3);
        pos.addY(5);
        assertEquals(2, pos.getX());
        assertEquals(8, pos.getY());
    }

    @Test
    public void test_equals() {
        Position pos1 = new Position(3, 4);
        Position pos2 = new Position(3, 4);
        Position pos3 = new Position(5, 6);

        assertTrue(pos1.equals(pos2));
        assertFalse(pos1.equals(pos3));
    }

    @Test
    public void test_to_string() {
        Position pos = new Position(7, 8);
        assertEquals("x :7| y :8", pos.toString());
    }
}

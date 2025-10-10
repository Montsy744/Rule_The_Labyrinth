package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    public void testPosition() {
        Position posTest = new Position(5, 5);
        assertEquals(5, posTest.getX());
        assertEquals(5, posTest.getY());
        posTest.setX(8);
        posTest.setY(9);
        assertEquals(8, posTest.getX());
        assertEquals(9, posTest.getY());
    }

    @Test
    public void testAddX() {
        Position posTest = new Position(2, 3);
        posTest.addX(4);
        assertEquals(6, posTest.getX());
        assertEquals(3, posTest.getY());
    }

    @Test
    public void testAddY() {
        Position posTest = new Position(2, 3);
        posTest.addY(5);
        assertEquals(2, posTest.getX());
        assertEquals(8, posTest.getY());
    }
}

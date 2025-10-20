package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CelluleTest {

    @Test
    void iD() {
        Cellule cel = new Cellule(Cellule.END_TYPE, 5);
        assertEquals("end", cel.getType());
        assertEquals(5, cel.getId());
        cel.setId(8);
        assertEquals(8, cel.getId());

    }

    @Test
    void geType() {
        assertEquals("wall", Cellule.WALL.getType());
        assertEquals("path", Cellule.PATH.getType());
        assertEquals("start", Cellule.START.getType());
        assertEquals("end", Cellule.END.getType());
        assertEquals("obstacle", Cellule.OBSTACLE.getType());
        assertEquals("item", Cellule.ITEM.getType());
    }
}

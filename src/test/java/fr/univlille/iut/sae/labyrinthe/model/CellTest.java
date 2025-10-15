package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CelluleTest {

    @Test
    void values() {
        Cellule[] values = Cellule.values();
        assertEquals(6, values.length);
        assertArrayEquals(
                new Cellule[]{Cellule.WALL, Cellule.PATH, Cellule.START, Cellule.END, Cellule.OBSTACLE, Cellule.ITEM},
                values
        );
    }

    @Test
    void valueOf() {
        assertEquals(Cellule.WALL, Cellule.valueOf("WALL"));
        assertEquals(Cellule.PATH, Cellule.valueOf("PATH"));
        assertEquals(Cellule.START, Cellule.valueOf("START"));
        assertEquals(Cellule.END, Cellule.valueOf("END"));
        assertEquals(Cellule.OBSTACLE, Cellule.valueOf("OBSTACLE"));
        assertEquals(Cellule.ITEM, Cellule.valueOf("ITEM"));
    }
}

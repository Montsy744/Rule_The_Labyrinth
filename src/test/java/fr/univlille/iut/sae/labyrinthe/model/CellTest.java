package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CellTest {

    @Test
    void values() {
        Cell[] values = Cell.values();
        assertEquals(6, values.length);
        assertArrayEquals(
                new Cell[]{Cell.WALL, Cell.PATH, Cell.START, Cell.END, Cell.OBSTACLE, Cell.ITEM},
                values
        );
    }

    @Test
    void valueOf() {
        assertEquals(Cell.WALL, Cell.valueOf("WALL"));
        assertEquals(Cell.PATH, Cell.valueOf("PATH"));
        assertEquals(Cell.START, Cell.valueOf("START"));
        assertEquals(Cell.END, Cell.valueOf("END"));
        assertEquals(Cell.OBSTACLE, Cell.valueOf("OBSTACLE"));
        assertEquals(Cell.ITEM, Cell.valueOf("ITEM"));
    }
}

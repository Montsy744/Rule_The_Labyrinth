package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CelluleTest {

    @Test
    public void test_cellule_initialization() {
        Cellule cell = new Cellule(Cellule.PATH_TYPE, 1);
        assertEquals(Cellule.PATH_TYPE, cell.getType());
        assertEquals(1, cell.getId());
    }

    @Test
    public void test_set_id() {
        Cellule cell = new Cellule(Cellule.END_TYPE, 5);
        cell.setId(10);
        assertEquals(10, cell.getId());
    }

    @Test
    public void test_predefined_cells() {
        assertEquals(Cellule.WALL_TYPE, Cellule.WALL.getType());
        assertEquals(Cellule.PATH_TYPE, Cellule.PATH.getType());
        assertEquals(Cellule.START_TYPE, Cellule.START.getType());
        assertEquals(Cellule.END_TYPE, Cellule.END.getType());
        assertEquals(Cellule.OBSTACLE_TYPE, Cellule.OBSTACLE.getType());
        assertEquals(Cellule.ITEM_TYPE, Cellule.ITEM.getType());
    }
}

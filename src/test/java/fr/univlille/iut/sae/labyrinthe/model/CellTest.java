package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.sae.labyrinthe.model.cellule.*;

class CelluleTest {

    @Test
    public void test_cellule_initialization() {
        Cellule cell = new CheminCellule(1);
        assertEquals(Cellule.PATH_TYPE, cell.getType());
        assertEquals(1, cell.getId());
    }

    @Test
    public void test_set_id() {
        Cellule cell = new FinCellule(5);
        cell.setId(10);
        assertEquals(10, cell.getId());
    }

    @Test
    public void test_predefined_cells() {
        assertEquals(Cellule.WALL_TYPE, CelluleFactory.WALL.getType());
        assertEquals(Cellule.PATH_TYPE, CelluleFactory.PATH.getType());
        assertEquals(Cellule.END_TYPE, CelluleFactory.END.getType());
        assertEquals(Cellule.OBSTACLE_TYPE, CelluleFactory.OBSTACLE.getType());
        assertEquals(Cellule.ITEM_TYPE, CelluleFactory.ITEM.getType());
    }

    @Test
    public void test_is_traversable() {
        Cellule wall = new MurCellule();
        Cellule path = new CheminCellule();
        Cellule obstacle = new ObstacleCellule();
        Cellule item = new ItemCellule();

        assertFalse(wall.isTraversable());
        assertTrue(path.isTraversable());
        assertFalse(obstacle.isTraversable());
        assertTrue(item.isTraversable());
    }

    @Test
    public void test_equals_and_hashcode() {
        Cellule cell1 = new CheminCellule(1);
        Cellule cell2 = new CheminCellule(1);
        Cellule cell3 = new CheminCellule(2);

        assertTrue(cell1.equals(cell2));
        assertFalse(cell1.equals(cell3));
        assertEquals(cell1.hashCode(), cell2.hashCode());
        assertFalse(cell1.hashCode() == cell3.hashCode());
    }

    @Test
    public void test_item_cellule() {
        ItemCellule item = new ItemCellule(1, "key");
        assertEquals(Cellule.ITEM_TYPE, item.getType());
        assertEquals("key", item.getItemName());

        item.setItemName("potion");
        assertEquals("potion", item.getItemName());
    }
}

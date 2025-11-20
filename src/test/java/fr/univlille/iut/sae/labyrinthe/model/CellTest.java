package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.CelluleFactory;
import fr.univlille.iut.sae.labyrinthe.model.cellule.CheminCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.FinCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ItemCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.MurCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ObstacleCellule;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.ItemType;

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
        Item keyItem = new Item(ItemType.KEY, new Position(0, 0));
        ItemCellule item = new ItemCellule(1, keyItem);
        assertEquals(Cellule.ITEM_TYPE, item.getType());
        assertEquals(keyItem, item.getItemName());

        Item potionItem = new Item(ItemType.HAMMER, new Position(1, 1));
        item.setItemName(potionItem);
        assertEquals(potionItem, item.getItemName());
        assertEquals(ItemType.HAMMER, item.getItemName().getType());
    }

    // Tests pour CelluleFactory
    @Test
    public void test_create_cellule_by_type() {
        Cellule wall = CelluleFactory.createCellule(Cellule.WALL_TYPE, 1);
        Cellule path = CelluleFactory.createCellule(Cellule.PATH_TYPE, 2);
        Cellule end = CelluleFactory.createCellule(Cellule.END_TYPE, 3);
        Cellule obstacle = CelluleFactory.createCellule(Cellule.OBSTACLE_TYPE, 4);
        Cellule item = CelluleFactory.createCellule(Cellule.ITEM_TYPE, 5);

        assertEquals(Cellule.WALL_TYPE, wall.getType());
        assertEquals(Cellule.PATH_TYPE, path.getType());
        assertEquals(Cellule.END_TYPE, end.getType());
        assertEquals(Cellule.OBSTACLE_TYPE, obstacle.getType());
        assertEquals(Cellule.ITEM_TYPE, item.getType());
    }

    @Test
    public void test_create_cellule_with_default_id() {
        Cellule wall = CelluleFactory.createCellule(Cellule.WALL_TYPE);
        assertEquals(0, wall.getId());
        assertEquals(Cellule.WALL_TYPE, wall.getType());
    }

    @Test
    public void test_create_specific_cellules() {
        Cellule wall = CelluleFactory.createWall(1);
        Cellule path = CelluleFactory.createPath(2);
        Cellule end = CelluleFactory.createEnd(3);
        Cellule obstacle = CelluleFactory.createObstacle(4);
        Item keyItem = new Item(ItemType.KEY, new Position(2, 2));
        Cellule item = CelluleFactory.createItem(5, keyItem);

        assertEquals(Cellule.WALL_TYPE, wall.getType());
        assertEquals(Cellule.PATH_TYPE, path.getType());
        assertEquals(Cellule.END_TYPE, end.getType());
        assertEquals(Cellule.OBSTACLE_TYPE, obstacle.getType());
        assertEquals(Cellule.ITEM_TYPE, item.getType());
        assertEquals(keyItem, ((ItemCellule) item).getItemName());
        assertEquals(ItemType.KEY, ((ItemCellule) item).getItemName().getType());
    }
}

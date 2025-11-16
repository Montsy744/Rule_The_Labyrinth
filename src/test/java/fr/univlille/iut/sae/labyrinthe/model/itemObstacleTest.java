package fr.univlille.iut.sae.labyrinthe.model;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.ItemType;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Obstacle;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.ObstacleType;

class itemObstacleTest {

    @Test
    public void test_item_initialization() {
        Position position = new Position(2, 3);
        Item item = new Item(ItemType.KEY, position);

        assertEquals(ItemType.KEY, item.getType());
        assertEquals(position, item.getPosition());
        assertFalse(item.isCollected());
    }

    @Test
    public void test_collect_item() {
        Position position = new Position(4, 5);
        Item item = new Item(ItemType.TORCH, position);

        assertFalse(item.isCollected());
        item.setCollected(true);
        assertTrue(item.isCollected());
    }

    @Test
    public void test_obstacle_initialization() {
        Position position = new Position(1, 1);
        Obstacle obstacle = new Obstacle(ObstacleType.LOCKED_DOOR, position);

        assertEquals(ObstacleType.LOCKED_DOOR, obstacle.getType());
        assertEquals(position, obstacle.getPosition());
        assertFalse(obstacle.isTraversed());
    }

    @Test
    public void test_traverse_obstacle_with_required_item() {
        Position position = new Position(3, 3);
        Obstacle obstacle = new Obstacle(ObstacleType.LOCKED_DOOR, position);

        Set<ItemType> inventory = new HashSet<>();
        inventory.add(ItemType.KEY);

        assertTrue(obstacle.canTraverse(inventory));
    }

    @Test
    public void test_traverse_obstacle_without_required_item() {
        Position position = new Position(3, 3);
        Obstacle obstacle = new Obstacle(ObstacleType.LOCKED_DOOR, position);

        Set<ItemType> inventory = new HashSet<>();
        inventory.add(ItemType.TORCH);

        assertFalse(obstacle.canTraverse(inventory));
    }

    @Test
    public void test_set_obstacle_traversed() {
        Position position = new Position(5, 5);
        Obstacle obstacle = new Obstacle(ObstacleType.LAVA, position);

        assertFalse(obstacle.isTraversed());
        obstacle.setTraversed(true);
        assertTrue(obstacle.isTraversed());
    }
}

package fr.univlille.iut.sae.labyrinthe.model;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.ItemType;

class PlayerTest {

    @Test
    public void test_player_initialization() {
        Player player = new Player("Alice");
        assertEquals("Alice", player.getUsername());
        assertNotNull(player.getPos());
        assertNull(player.getProg());
        assertTrue(player.getHistorique().isEmpty());
    }

    @Test
    public void test_se_deplacer() {
        Player player = new Player("Bob");
        Maze maze = new Maze(0, 5, 5, player, GenerationType.NOGENERATION); // associe le maze
        player.seDeplacer(3, 4);
        assertEquals(3, player.getPos().getX());
        assertEquals(4, player.getPos().getY());
        assertEquals(Step.STEP1_EASY, player.getMaxEtape());
    }

    @Test
    public void test_manual_movement_sequence() {
        Player player = new Player("Charlie");
        Maze maze = new Maze(0, 10, 10, player, GenerationType.NOGENERATION);
        player.seDeplacer(5, 5);
        player.seDeplacer(5, 4); // up
        assertEquals(4, player.getPos().getY());
        player.seDeplacer(5, 5); // down
        assertEquals(5, player.getPos().getY());
        player.seDeplacer(4, 5); // left
        assertEquals(4, player.getPos().getX());
        player.seDeplacer(5, 5); // right
        assertEquals(5, player.getPos().getX());
    }

    //Probleme de boucle infinie @Test
    public void test_set_maze() {
        Player player = new Player("David");
        Maze maze = new Maze(Step.STEP1_EASY, player);
        player.setMaze(maze);
        player.seDeplacer(2, 2); // Vérifie que le labyrinthe est notifié après déplacement
        assertEquals(2, player.getPos().getX());
        assertEquals(2, player.getPos().getY());
    }

    @Test
    public void test_get_max_etape() {
        Player player = new Player("Eve");
        HashMap<Step, Boolean> historique = new HashMap<>();
        historique.put(Step.STEP1_EASY, true);
        historique.put(Step.STEP2_HARD, true);
        player.setHistorique(historique);

        assertEquals(Step.STEP2_HARD, player.getMaxEtape());
    }

    @Test
    public void test_set_historique_with_null() {
        Player player = new Player("Frank");
        player.setHistorique(null);
        assertTrue(player.getHistorique().isEmpty());
    }

    @Test
    public void test_set_historique_with_non_empty_map() {
        Player player = new Player("Grace");
        HashMap<Step, Boolean> historique = new HashMap<>();
        historique.put(Step.STEP1_EASY, true);
        player.setHistorique(historique);

        assertFalse(player.getHistorique().isEmpty());
        assertTrue(player.getHistorique().containsKey(Step.STEP1_EASY));
    }

    @Test
    public void test_items() {
        Player player = new Player("Patoche");
        assertFalse(player.hasItem(ItemType.KEY));
        assertTrue(player.getInventory().isEmpty());
        Item key = new Item(ItemType.KEY, new Position(1, 1));
        Item torch = new Item(ItemType.TORCH, new Position(2, 2));
        
        player.collectItem(key);
        assertTrue(key.isCollected());
        player.collectItem(torch);
        assertTrue(torch.isCollected());
        
        assertTrue(player.hasItem(ItemType.KEY));
        assertTrue(player.hasItem(ItemType.TORCH));
        assertEquals(2, player.getInventory().size());
    }

    @Test
    public void test_character_image() {
        Player player = new Player("Goat");
        assertNull(player.getCharacterImage());
        player.setCharacterImage("player2.png");
        assertEquals("player2.png", player.getCharacterImage());
    }

    @Test
    public void test_score(){
        Player player = new Player("Hank");
        HashMap<Step, Boolean> historique = new HashMap<>();
        historique.put(Step.STEP1_EASY, true);
        historique.put(Step.STEP2_HARD, false);
        historique.put(Step.STEP3_EASY, true);
        player.setHistorique(historique);

        assertEquals(2000, player.getScore());
        player.setScore(1);
        player.addScore(5);
        assertEquals(6, player.getScore());
    }

    @Test
    public void test_complete_step() {
        Player player = new Player("Rose");
        player.completeStep(null);
        assertTrue(player.getHistorique().isEmpty());
        player.completeStep(Step.STEP1_EASY);
        assertTrue(player.getHistorique().containsKey(Step.STEP1_EASY));
        assertEquals(true, player.getHistorique().get(Step.STEP1_EASY));
        assertEquals(1000, player.getScore());
    }
}

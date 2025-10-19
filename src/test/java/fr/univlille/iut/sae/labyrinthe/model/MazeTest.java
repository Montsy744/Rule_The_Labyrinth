package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MazeTest {

    @Test
    void MazeTest() {
        Player player = new Player("TestPlayer");

        Maze labEasy = new Maze(Step.STEP1_EASY, player);
        assertNotNull(labEasy);
        assertEquals(player, labEasy.getPlayer());
        System.out.println("Easy Labyrinth:\n" + labEasy);

        Maze labMedium = new Maze(Step.STEP1_MEDIUM, player);
        assertNotNull(labMedium);
        assertEquals(player, labMedium.getPlayer());
        System.out.println("Medium Labyrinth:\n" + labMedium);

        Maze labHard = new Maze(Step.STEP1_HARD, player);
        assertNotNull(labHard);
        assertEquals(player, labHard.getPlayer());
        System.out.println("Hard Labyrinth:\n" + labHard);
    }
}

package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LabyrinthTest {

    @Test
    void labyrinthTest() {
        Player player = new Player("TestPlayer");

        Labyrinth labEasy = new Labyrinth(Step.STEP1_EASY, player);
        assertNotNull(labEasy);
        assertEquals(player, labEasy.getPlayer());
        System.out.println("Easy Labyrinth:\n" + labEasy);

        Labyrinth labMedium = new Labyrinth(Step.STEP1_MEDIUM, player);
        assertNotNull(labMedium);
        assertEquals(player, labMedium.getPlayer());
        System.out.println("Medium Labyrinth:\n" + labMedium);

        Labyrinth labHard = new Labyrinth(Step.STEP1_HARD, player);
        assertNotNull(labHard);
        assertEquals(player, labHard.getPlayer());
        System.out.println("Hard Labyrinth:\n" + labHard);
    }
}

package fr.univlille.iut.sae.labyrinthe.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.sae.labyrinthe.model.Player;

public class StartProgressiveControllerTest {

    @Test
    public void test_setPlayer_without_label() {
        StartProgressiveController controller = new StartProgressiveController();
        Player player = new Player("Bob");

        controller.setPlayer(player);

        assertNotNull(player);
    }
}

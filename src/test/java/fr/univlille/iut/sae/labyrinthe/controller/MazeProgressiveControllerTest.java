package fr.univlille.iut.sae.labyrinthe.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class MazeProgressiveControllerTest {

    @Test
    public void test_controller_creation() {
        MazeProgressiveController controller = new MazeProgressiveController();
        assertNotNull(controller);
    }
}

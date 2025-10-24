package fr.univlille.iut.sae.labyrinthe.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class MazeFreeControllerTest {

    @Test
    public void test_controller_creation() {
        MazeFreeController controller = new MazeFreeController();
        assertNotNull(controller);
    }
}

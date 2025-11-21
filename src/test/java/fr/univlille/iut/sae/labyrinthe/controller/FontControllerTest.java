package fr.univlille.iut.sae.labyrinthe.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;
import javafx.scene.text.Font;

public class FontControllerTest {
    @Test
    public void test_controller_creation() {
        FontController controller = new FontController();
        assertNotNull(controller);
    }

    @Disabled
    @Test
    public void test_sizes() {
        Font sourGummy = FontController.getSourGummy();
        Font title = FontController.getTitleFont();
        Font texte = FontController.getTexteFont();
        Font sourGummy24 = FontController.getSourGummy(24);
        Font title32 = FontController.getTitleFont(32);
        Font texte48 = FontController.getTexteFont(48);
        
        assertNotNull(sourGummy);
        assertEquals(16.0, sourGummy.getSize());
        assertEquals(16.0, title.getSize());
        assertEquals(16.0, texte.getSize());
        assertEquals(24.0, sourGummy24.getSize());
        assertEquals(32.0, title32.getSize());
        assertEquals(48.0, texte48.getSize());
    }
}

package fr.univlille.iut.sae.labyrinthe.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import javafx.scene.text.Font;

public class FontControllerTest {
    public static void initJavaFX() {
        // Initialiser nécessaire pour les tests
        try {
            com.sun.javafx.application.PlatformImpl.startup(() -> {});
        } catch (Exception e) { }
    }

    @Test
    public void test_controller_creation() {
        FontController controller = new FontController();
        assertNotNull(controller);
    }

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

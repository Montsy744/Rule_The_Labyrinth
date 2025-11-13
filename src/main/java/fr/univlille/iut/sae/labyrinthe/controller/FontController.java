package fr.univlille.iut.sae.labyrinthe.controller;

import javafx.scene.text.Font;

public class FontController {
    // Méthodes pour obtenir la police avec une taille par défaut de 16
    public static Font getSourGummy() {
        return getSourGummy(16);
    }
    
    public static Font getTitleFont() {
        return getTitleFont(16);
    }
    
    public static Font getTexteFont() {
        return getTexteFont(16);
    }
    
    // Méthodes pour obtenir la police avec une taille personnalisée
    public static Font getSourGummy(double size) {
        Font font = Font.loadFont(
            FontController.class.getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/fonts/SourGummy_Expanded-Light.ttf"), 
            size
        );
        if (font == null) {
            System.err.println("Erreur: Impossible de charger la police SourGummy");
            return Font.font("System", size);
        }
        return font;
    }
    
    public static Font getTitleFont(double size) {
        Font font = Font.loadFont(
            FontController.class.getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/fonts/GrenzeGotisch-Bold.ttf"), 
            size
        );
        if (font == null) {
            System.err.println("Erreur: Impossible de charger la police GrenzeGotisch");
            return Font.font("System", size);
        }
        return font;
    }
    
    public static Font getTexteFont(double size) {
        Font font = Font.loadFont(
            FontController.class.getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/fonts/Metamorphous-Regular.ttf"), 
            size
        );
        if (font == null) {
            System.err.println("Erreur: Impossible de charger la police Metamorphous");
            return Font.font("System", size);
        }
        return font;
    }
}

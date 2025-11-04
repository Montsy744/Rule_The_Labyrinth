package fr.univlille.iut.sae.labyrinthe.controller;

import javafx.scene.text.Font;

public class FontController {
    private static Font sourGummy;
    
    public static Font getSourGummy() {
        if (sourGummy == null) {
            sourGummy = Font.loadFont(
                FontController.class.getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/fonts/SourGummy_Expanded-Light.ttf"), 
                16
            );
            if (sourGummy == null) {
                System.err.println("Erreur: Impossible de charger la police SourGummy");
                sourGummy = Font.getDefault(); // Police par défaut en fallback
            }
        }
        return sourGummy;
    }
    
    // Méthode pour obtenir la police avec une taille personnalisée
    public static Font getSourGummy(double size) {
        Font base = getSourGummy();
        return Font.font(base.getFamily(), size);
    }
}

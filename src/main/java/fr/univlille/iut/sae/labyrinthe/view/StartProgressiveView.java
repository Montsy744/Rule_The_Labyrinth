package fr.univlille.iut.sae.labyrinthe.view;

import javafx.stage.Stage;

public class StartProgressiveView {
    
     public void show(Stage stage) {
        ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/StartProgressive.fxml",
            "RTL - Accueil"
        );
    }
}

package fr.univlille.iut.sae.labyrinthe.view;

import javafx.stage.Stage;

public class MazeProgressiveView {
    
     public void show(Stage stage) {
        ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/MazeProgressive.fxml",
            "RTL - Labyrinthe mode progressif"
        );
    }
}

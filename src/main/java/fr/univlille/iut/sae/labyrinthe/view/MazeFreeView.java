package fr.univlille.iut.sae.labyrinthe.view;

import javafx.stage.Stage;

public class MazeFreeView {
    
     public void show(Stage stage) {
        ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/MazeFree.fxml",
            "RTL - Labyrinthe Libre"
        );
    }
}

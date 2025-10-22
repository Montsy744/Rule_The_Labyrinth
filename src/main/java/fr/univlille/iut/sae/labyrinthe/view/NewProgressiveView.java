package fr.univlille.iut.sae.labyrinthe.view;

import javafx.stage.Stage;

public class NewProgressiveView {
    
    public void show(Stage stage) {
        ViewLoader.showControl(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/NewProgressive.fxml",
            "RTL - Créer un compte"
        );
    }

}

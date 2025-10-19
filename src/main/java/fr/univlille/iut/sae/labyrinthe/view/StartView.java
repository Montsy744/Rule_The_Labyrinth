package fr.univlille.iut.sae.labyrinthe.view;

import javafx.stage.Stage;

public class StartView {

    public void show(Stage stage) {
        ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/Start.fxml",
            "RTL - Accueil"
        );
    }
}
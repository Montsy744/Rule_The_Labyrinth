package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.controller.ChooseSkinController;
import javafx.stage.Stage;

public class ChooseSkinView {
    public ChooseSkinController show(Stage stage) {
        return ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/ChooseSkin.fxml",
            "RTL"
        );
    }
}

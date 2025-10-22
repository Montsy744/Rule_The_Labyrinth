package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.controller.NewProgressiveController;
import javafx.stage.Stage;

public class NewProgressiveView {
    
    public NewProgressiveController show(Stage stage) {
        return ViewLoader.showControl(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/NewProgressive.fxml",
            "RTL - Créer un compte"
        );
    }

    /*
    public void show(Stage stage) {
        ViewLoader.showControl(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/NewProgressive.fxml",
            "RTL - Créer un compte"
        );
    }
    */
}

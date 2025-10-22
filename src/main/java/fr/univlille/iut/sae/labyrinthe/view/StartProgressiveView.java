package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.controller.StartProgressiveController;
import javafx.stage.Stage;

public class StartProgressiveView {
    
    public StartProgressiveController show(Stage stage) {
        return ViewLoader.showControl(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/StartProgressive.fxml",
            "RTL - Accueil"
        );
    }

    /*
    public void show(Stage stage) {
        ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/StartProgressive.fxml",
            "RTL - Accueil"
        );
    }
    */
}

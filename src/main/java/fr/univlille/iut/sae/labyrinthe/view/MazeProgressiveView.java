package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.controller.MazeProgressiveController;
import javafx.stage.Stage;

public class MazeProgressiveView {
    
    public MazeProgressiveController show(Stage stage) {
        return ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/MazeProgressive.fxml",
            "RTL - Labyrinthe mode progressif"
        );
    }
}

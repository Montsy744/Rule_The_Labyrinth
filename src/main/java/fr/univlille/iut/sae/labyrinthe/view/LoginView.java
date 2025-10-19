package fr.univlille.iut.sae.labyrinthe.view;

import javafx.stage.Stage;

public class LoginView {

    public void show(Stage stage) {
        ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/Login.fxml",
            "RTL - Login"
        );
    }
}

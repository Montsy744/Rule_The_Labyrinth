package fr.univlille.iut.sae.labyrinthe.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StartView {

    public void show(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univlille/iut/sae/labyrinthe/view/Start.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("RTL - Accueil");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
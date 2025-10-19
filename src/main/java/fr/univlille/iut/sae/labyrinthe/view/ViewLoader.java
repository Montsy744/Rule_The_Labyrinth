package fr.univlille.iut.sae.labyrinthe.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public abstract class ViewLoader {

    public static void show(Stage stage, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(ViewLoader.class.getResource(fxmlPath));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* Exemple d'utilisation dans une vue :

    public void show(Stage stage) {
        ViewLoader.show(
            stage,
            "/fr/univlille/iut/sae/labyrinthe/view/Start.fxml",
            "RTL - Accueil"
        );
    }
        
     */
}

package fr.univlille.iut.sae.labyrinthe.view;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

public abstract class ViewLoader {

    public static <T> T show(Stage stage, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(ViewLoader.class.getResource(fxmlPath));
            Parent root = loader.load();

            Scene scene;
            if (stage.getScene() == null) {
                // Si le Stage n'a pas encore de scène, on en crée une nouvelle (obligatoire au lancement)
                scene = new Scene(root);
                stage.setScene(scene);
            } else {
                // Sinon, on réutilise la scène existante et on change sa racine
                scene = stage.getScene();
                scene.setRoot(root);
            }

            // Si la racine est un Region on occupe tout l'espace disponible
            // (BorderPane, VBox, HBox, StackPane ... )
            if (root instanceof Region region) {
                region.prefWidthProperty().bind(scene.widthProperty());
                region.prefHeightProperty().bind(scene.heightProperty());
            }

            // Mise à jour du titre et affichage du Stage
            stage.setTitle(title);
            stage.setMaximized(true);
            stage.show();

            // Retourne le contrôleur associé au FXML
            return loader.getController();
        } catch (IOException e) {
            // Affiche l'erreur si le FXML n'a pas pu être chargé
            e.printStackTrace();
            return null;
        }
    }
}

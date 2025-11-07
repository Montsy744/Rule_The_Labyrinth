package fr.univlille.iut.sae.labyrinthe.view;

import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

public abstract class ViewLoader {

    public static void show(Stage stage, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(ViewLoader.class.getResource(fxmlPath));
            Parent root = loader.load();

            Scene scene;
            if (stage.getScene() == null) {
                scene = new Scene(root);
                stage.setScene(scene);
            } else {
                scene = stage.getScene();
                scene.setRoot(root);
            }

            final Scene finalScene = scene;

            // Si la racine est un Region, lier sa taille à la scène
            if (root instanceof Region region) {
                region.prefWidthProperty().bind(finalScene.widthProperty());
                region.prefHeightProperty().bind(finalScene.heightProperty());
            }

            stage.setTitle(title);
            stage.show();

            // Maximiser et recalculer le layout après affichage
            Platform.runLater(() -> {
                stage.setMaximized(true);
                finalScene.getRoot().requestLayout();
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static <T> T showControl(Stage stage, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(ViewLoader.class.getResource(fxmlPath));
            Parent root = loader.load();

            Scene scene;
            if (stage.getScene() == null) {
                scene = new Scene(root);
                stage.setScene(scene);
            } else {
                scene = stage.getScene();
                scene.setRoot(root);
            }

            final Scene finalScene = scene;

            if (root instanceof Region region) {
                region.prefWidthProperty().bind(finalScene.widthProperty());
                region.prefHeightProperty().bind(finalScene.heightProperty());
            }

            stage.setTitle(title);
            stage.show();

            Platform.runLater(() -> {
                stage.setMaximized(true);
                finalScene.getRoot().requestLayout();
            });

            return loader.getController();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

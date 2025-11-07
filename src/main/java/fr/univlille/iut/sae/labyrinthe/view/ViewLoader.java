package fr.univlille.iut.sae.labyrinthe.view;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

/**
 * Classe utilitaire abstraite pour charger et afficher des vues FXML.
 * <p>
 * Fournit une méthode générique permettant de charger un fichier FXML, d'affecter
 * sa racine à un {@link Stage} existant ou d'en créer une nouvelle scène,
 * et de retourner le contrôleur associé.
 * </p>
 */
public abstract class ViewLoader {

    /**
     * Charge un fichier FXML, affiche la vue dans le {@link Stage} fourni
     * et retourne le contrôleur associé.
     * <p>
     * Si le stage n'a pas encore de scène, une nouvelle scène est créée. Sinon,
     * la racine de la scène existante est remplacée par celle du FXML.
     * La racine est automatiquement redimensionnée si c'est un {@link Region}.
     * </p>
     *
     * @param <T>       Type du contrôleur associé au FXML
     * @param stage     Stage dans lequel afficher la vue
     * @param fxmlPath  chemin relatif vers le fichier FXML
     * @param title     titre à afficher dans la fenêtre
     * @return le contrôleur associé au fichier FXML, ou {@code null} si le chargement échoue
     */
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

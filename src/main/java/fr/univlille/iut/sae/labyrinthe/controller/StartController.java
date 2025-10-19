package fr.univlille.iut.sae.labyrinthe.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StartController {

    @FXML
    public void goModeLibre(ActionEvent event) throws Exception {
        loadScene(event, "/fr/univlille/iut/sae/labyrinthe/view/MazeFree.fxml", "RTL - Mode Libre");
    }

    @FXML
    public void goModeProgression(ActionEvent event) throws Exception {
        loadScene(event, "/fr/univlille/iut/sae/labyrinthe/view/NewProgressive.fxml", "RTL - Mode Progression");
    }

    @FXML
    public void goChargerProfil(ActionEvent event) throws Exception {
        loadScene(event, "/fr/univlille/iut/sae/labyrinthe/view/Login.fxml", "RTL - Charger Profil");
    }

    private void loadScene(ActionEvent event, String fxmlPath, String title) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle(title);
        stage.show();
    }
}
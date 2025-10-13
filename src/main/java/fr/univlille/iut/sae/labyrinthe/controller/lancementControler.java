package main.java.fr.univlille.iut.sae.labyrinthe.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class lancementControler {
    @FXML
    private Button btnModeLibre;

    @FXML
    private Button btnModeProgression;

    @FXML
    private Button btnChargerProfil;

    @FXML
    public void goModeLibre(ActionEvent event) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(".fxml"));
        Parent root = fxmlLoader.load();
        
        Scene scene = new Scene(root);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // Récupère la scène actuelle
        stage.setScene(scene);
        stage.setTitle("RTL - Mode Libre");
        stage.show();
    }

    @FXML
    public void goModeProgression(ActionEvent event) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(".fxml"));
        Parent root = fxmlLoader.load();

        Scene scene = new Scene(root);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // Récupère la scène actuelle
        stage.setScene(scene);
        stage.setTitle("RTL - Mode Progression");
        stage.show();
    }
}

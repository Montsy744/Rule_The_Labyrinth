package fr.univlille.iut.sae.labyrinthe.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NewProgressiveController {
    
    @FXML
    private Button btnGoHome;

    @FXML
    private Button btnConfirmer;

    @FXML
    private TextField pseudo;

    @FXML
    public void goHome(ActionEvent event) throws Exception {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univlille/iut/sae/labyrinthe/view/Start.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Labyrinthe");
            stage.show();
    }

    @FXML
    public void confirmer(ActionEvent event) throws Exception {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univlille/iut/sae/labyrinthe/view/StartProgressive.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Labyrinthe");
            stage.show();
    }
}

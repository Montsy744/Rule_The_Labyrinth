package fr.univlille.iut.sae.labyrinthe.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class MazeProgressiveController {
    
    @FXML
    private Button btnGoHome;

    @FXML
    private Button btnChangeNiv;

    @FXML
    private Button btnChangeDiff;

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
    public void changeNiveau(ActionEvent event) throws Exception {
        
    }

    @FXML
    public void changeDiff(ActionEvent event) throws Exception {
        
    }
}

package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class MazeProgressiveController {

    @FXML
    private Button btnChangeNiv;

    @FXML
    private Button btnChangeDiff;

    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    @FXML
    public void changeNiveau(ActionEvent event) throws Exception {
        
    }

    @FXML
    public void changeDiff(ActionEvent event) throws Exception {
        
    }
}

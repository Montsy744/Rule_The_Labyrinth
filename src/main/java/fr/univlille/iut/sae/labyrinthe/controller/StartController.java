package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.LoginView;
import fr.univlille.iut.sae.labyrinthe.view.MazeFreeView;
import fr.univlille.iut.sae.labyrinthe.view.NewProgressiveView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class StartController {

    @FXML
    public void goModeLibre(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        MazeFreeView MazeFree = new MazeFreeView();
        MazeFree.show(stage);
    }

    @FXML
    public void goModeProgression(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        NewProgressiveView progressiveView = new NewProgressiveView();
        progressiveView.show(stage);
    }



    @FXML
    public void goChargerProfil(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        LoginView loginView = new LoginView();
        loginView.show(stage);
    }
}
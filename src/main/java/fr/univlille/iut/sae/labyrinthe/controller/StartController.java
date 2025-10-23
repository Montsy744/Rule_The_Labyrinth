package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.LoginView;
import fr.univlille.iut.sae.labyrinthe.view.MazeFreeView;
import fr.univlille.iut.sae.labyrinthe.view.NewProgressiveView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class StartController {

    /**
     * Permet de passer au mode libre.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goModeLibre(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        MazeFreeView MazeFree = new MazeFreeView();
        MazeFree.show(stage);
    }

    /**
     * Permet de passer au mode progression.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goModeProgression(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        NewProgressiveView progressiveView = new NewProgressiveView();
        progressiveView.show(stage);
    }

    /**
     * Permet de charger un profil utilisateur.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goChargerProfil(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        LoginView loginView = new LoginView();
        loginView.show(stage);
    }
}
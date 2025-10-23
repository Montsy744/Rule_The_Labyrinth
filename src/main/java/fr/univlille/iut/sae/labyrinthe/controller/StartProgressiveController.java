package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.MazeProgressiveView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class StartProgressiveController {

    private Player player;

    @FXML
    private Label pseudoLabel;

    /**
     * Définit le joueur actuel et met à jour le label pseudo si nécessaire.
     * 
     * @param player le joueur à définir
     */
    public void setPlayer(Player player) {
        this.player = player;
        if (pseudoLabel != null) {
            pseudoLabel.setText(player.getUsername());
        }
    }
    
    /**
     * Retourne à l'écran d'accueil.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    /**
     * Passe à l'écran du labyrinthe progressif.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goMaze(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        MazeProgressiveView MazeProgressiveView = new MazeProgressiveView();
        MazeProgressiveController controller = MazeProgressiveView.show(stage);
        controller.setPlayer(player);
    }

    /*
     * Label pseudo existant, à utiliser ou non
     */
}
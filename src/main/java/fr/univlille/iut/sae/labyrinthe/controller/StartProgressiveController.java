package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.MazeProgressiveView;
import fr.univlille.iut.sae.labyrinthe.view.StartProgressiveView;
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

    public void setPlayer(Player player) {
        this.player = player;
        if (pseudoLabel != null) {
            pseudoLabel.setText(player.getUsername());
        }
    }
    
    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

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
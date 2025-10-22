package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.StartProgressiveView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML 
    private TextField pseudoField;

    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    @FXML
    public void login(ActionEvent event) throws Exception {
        /*
        * todo :
        * vérifier que le pseudo indiqué existe parmis les joueurs, message d'erreur sinon
        */

        if (this.pseudoField.getText().length() >= 3) { // à modifier
            Player player = new Player(this.pseudoField.getText());

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            StartProgressiveView startProgressiveView = new StartProgressiveView();
            StartProgressiveController controller = startProgressiveView.show(stage);
            controller.setPlayer(player);
        }
    }
}

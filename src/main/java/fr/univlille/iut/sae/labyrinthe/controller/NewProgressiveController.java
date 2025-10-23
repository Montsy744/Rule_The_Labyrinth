package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.PlayerLogin;
import fr.univlille.iut.sae.labyrinthe.view.StartProgressiveView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NewProgressiveController {

    @FXML private TextField tfPseudo;
    @FXML private Label lblMessage;

    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    @FXML
    public void confirmer(ActionEvent event) throws Exception {
        String pseudo = tfPseudo.getText().trim();
        if (pseudo.isEmpty()) {
            lblMessage.setText("Entrez un pseudo non vide.");
            return;
        }
        if (pseudo.length() < 3) {
            lblMessage.setText("Pseudo trop court (>= 3 caractères).");
            return;
        }

        PlayerLogin manager = PlayerLogin.getInstance();
        if (manager.usernameExists(pseudo)) {
            lblMessage.setText("Pseudo déjà pris, choisissez-en un autre.");
            return;
        }

        // créer et sauvegarder le joueur
        Player newPlayer = new Player(pseudo);
        boolean ok = manager.addPlayer(newPlayer);
        if (!ok) {
            lblMessage.setText("Impossible de créer le compte. Réessayez.");
            return;
        }

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartProgressiveView startProgressiveView = new StartProgressiveView();
        StartProgressiveController controller = startProgressiveView.show(stage);
        controller.setPlayer(newPlayer);
    }
}


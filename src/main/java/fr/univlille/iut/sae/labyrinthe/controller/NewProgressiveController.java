package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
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
    private TextField pseudoField;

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
        startProgressiveView.show(stage);
        /*
         * todo :
         * - Vérifier si le nom est disponible (pas pris, pas trop court-long), envoyer message d'erreur sinon
         * - S'il est possible, exécuter le code d'en dessous
         */
        
        if (this.pseudoField.getText().length() >= 3) { 
            Player player = new Player(this.pseudoField.getText());

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            StartProgressiveView startProgressiveView = new StartProgressiveView();
            StartProgressiveController controller = startProgressiveView.show(stage);
            controller.setPlayer(player);
        }
    }
}

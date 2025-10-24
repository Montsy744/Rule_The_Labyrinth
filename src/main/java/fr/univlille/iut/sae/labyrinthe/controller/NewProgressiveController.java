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
     * Confirme la création d'un nouveau joueur et redirige vers l'écran de progression.
     * <p>
     * Vérifie que le pseudo est valide et non déjà pris. Si toutes les conditions
     * sont remplies, le joueur est créé et sauvegardé.
     * </p>
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void confirmer(ActionEvent event) throws Exception {
        String pseudo = tfPseudo.getText().trim();
        if (pseudo.isEmpty()) {
            lblMessage.setText("Entrez un pseudo non vide.");
            return;
        }
        if (pseudo.length() < 3) {
            lblMessage.setText("Pseudo trop court (inférieur/égal à 3 caractères).");
            return;
        }
        if (pseudo.length() > 33) {
            lblMessage.setText("Pseudo trop long (supérieur à 32 caractères).");
            return;
        }
        if (!pseudo.matches("^[a-z0-9A-Z_-]+$")){
            // Parcourt le String du début à la fin (^ et $),
            // renvoie true (+) s'il est uniquement composé de lettres de l'alphabet (a à z, A à Z), chiffres, tiret, underscore
            // sinon, renvoie false (inversé avec le !) 
            lblMessage.setText("Attention ! Vous avez saisi des caractères invalides.");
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


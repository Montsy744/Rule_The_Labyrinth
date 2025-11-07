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

/**
 * Contrôleur pour l'écran de connexion.
 * <p>
 * Permet à un joueur existant de se connecter avec son pseudo
 * et de rediriger vers l'écran de progression.
 * </p>
 */
public class LoginController {

    @FXML private TextField tfPseudo;
    @FXML private Label lblMessage;
    @FXML 
    private TextField pseudoField;

    /**
     * Retourne à l'écran d'accueil.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    /**
     * Permet à un joueur de se connecter avec son pseudo.
     * <p>
     * Si le pseudo est vide ou introuvable, un message d'erreur est affiché.
     * Sinon, l'utilisateur est redirigé vers l'écran de progression.
     * </p>
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void login(ActionEvent event) throws Exception {
        String pseudo = tfPseudo.getText().trim();
        if (pseudo.isEmpty()) {
            lblMessage.setText("Entrez un pseudo.");
            return;
        }

        PlayerLogin manager = PlayerLogin.getInstance();
        Player p = manager.getPlayer(pseudo);
        if (p == null) {
            lblMessage.setText("Pseudo introuvable. Créez un compte d'abord.");
            return;
        }

        // joueur trouvé -> continuer vers l'écran suivant
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartProgressiveView startProgressiveView = new StartProgressiveView();
        StartProgressiveController controller = startProgressiveView.show(stage);
        controller.setPlayer(p);
    }
}

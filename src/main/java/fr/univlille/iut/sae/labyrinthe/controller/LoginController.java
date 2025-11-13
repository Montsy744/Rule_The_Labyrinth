package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.PlayerLogin;
import fr.univlille.iut.sae.labyrinthe.view.ChooseSkinView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Contrôleur pour l'écran de connexion.
 * <p>
 * Permet à un joueur existant de se connecter avec son pseudo
 * et de rediriger vers l'écran de progression.
 * </p>
 */
public class LoginController {

    @FXML private TextField tfPseudo; // champ de saisie principal
    @FXML private Label lblMessage;   // message d'erreur / info
    // Nouveaux éléments pour appliquer le style cohérent
    @FXML private BorderPane paneGeneral;
    @FXML private Label title, connectTitle, pseudo;
    @FXML private Button btnGoHome, btnLogin;

    private String cssButton =  "-fx-background-color: #404F39;" +
                                "-fx-border-color: #000000;" +
                                "-fx-border-radius: 10px;" +
                                "-fx-border-width: 2px;" + 
                                "-fx-text-fill: #FFFFFF;";

    private final String cssBackground = "-fx-background-color: #0D0E0D;" +
                                "-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/fondAcceuil.jpg');" +
                                "-fx-background-repeat: no-repeat;" +
                                "-fx-background-position: center top;" +
                                "-fx-background-size: cover;";

    private final String cssTitre = "-fx-text-fill: #425239;" +
                        "-fx-background-color: rgba(3, 27, 15, 0.6);" +
                        "-fx-border-color: #425239;" +
                        "-fx-border-width: 5px;" +
                        "-fx-border-radius: 10px;"
                        + "-fx-padding: 10px 100px;";

    private final String cssLabel = "-fx-text-fill: #FFFFFF;";

    private final String cssTextField = "-fx-border-color: #425239";

    @FXML
    private void initialize() {
        if (paneGeneral != null) paneGeneral.setStyle(cssBackground);
        if (btnGoHome != null) btnGoHome.setStyle(cssButton);
        btnGoHome.setFont(FontController.getTexteFont());

        if (btnLogin != null) btnLogin.setStyle(cssButton);
        btnLogin.setFont(FontController.getTexteFont());

        if (title != null) title.setStyle(cssTitre);
        if (title != null) title.setFont(FontController.getTitleFont(36));

        if (lblMessage != null) lblMessage.setStyle(cssLabel);
        if (lblMessage != null) lblMessage.setFont(FontController.getTexteFont());

        if (connectTitle != null) connectTitle.setStyle(cssLabel);
        if (connectTitle != null) connectTitle.setFont(FontController.getTexteFont());

        if (pseudo != null) pseudo.setStyle(cssLabel);
        if (pseudo != null) pseudo.setFont(FontController.getTexteFont());

        if (tfPseudo != null) tfPseudo.setStyle(cssTextField);
        tfPseudo.setFont(FontController.getTexteFont());

        // Police personnalisée SourGummy sur le titre secondaire
        if (connectTitle != null) connectTitle.setFont(FontController.getSourGummy(30));
    }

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
        ChooseSkinView chooseSkinView = new ChooseSkinView();
        ChooseSkinController controller = chooseSkinView.show(stage);
        controller.setPlayer(p);
    }

}

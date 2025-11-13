package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.PlayerLogin;
import fr.univlille.iut.sae.labyrinthe.view.ChooseSkinView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Contrôleur pour la création d'un nouveau joueur en mode progressif.
 * <p>
 * Permet de saisir un pseudo, de vérifier sa validité, de créer le joueur
 * et de rediriger vers l'écran de progression.
 * </p>
 */
public class NewProgressiveController {

    @FXML private TextField tfPseudo;
    @FXML private Label lblMessage, title, newGame, explication, pseudo;
    @FXML private Button btnGoHome, btnConfirmer;
    @FXML private BorderPane paneGeneral;
    @FXML private ComboBox<String> cbCharacters;

    private String cssButton =  "-fx-background-color: #404F39;" +
                                "-fx-border-color: #000000;" +
                                "-fx-border-radius: 10px;" +
                                "-fx-border-width: 2px;" + 
                                "-fx-text-fill: #FFFFFF;";
    
    private String cssBackground = "-fx-background-color: #0D0E0D;"
                                + "-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/fondAcceuil.jpg');"
                                + "-fx-background-repeat: no-repeat;"
                                + "-fx-background-position: center top;"
                                + "-fx-background-size: cover;";

    private String cssTitre = "-fx-text-fill: #425239;"
                        + "-fx-background-color: rgba(3, 27, 15, 0.6);"
                        + "-fx-border-color: #425239;"
                        +"-fx-border-width: 5px;"
                        + "-fx-border-radius: 10px;"
                        + "-fx-padding: 10px 100px;";

    private String cssLabel = "-fx-text-fill: #FFFFFF;";

    private String cssTextField = "-fx-border-color: #425239";
    
    /**
     * Initialise le contrôleur.
     * <p>
     * Configure le style CSS des composants et prépare l'interface utilisateur.
     * Cette méthode est appelée automatiquement après le chargement de la vue FXML.
     * </p>
     */
    @FXML
    private void initialize() {
        paneGeneral.setStyle(cssBackground);

        btnConfirmer.setStyle(cssButton);
        btnConfirmer.setFont(FontController.getTexteFont());

        btnGoHome.setStyle(cssButton);
        btnGoHome.setFont(FontController.getTexteFont());

        title.setStyle(cssTitre);
        title.setFont(FontController.getTitleFont(36));

        lblMessage.setStyle(cssLabel);
        lblMessage.setFont(FontController.getTexteFont());

        newGame.setStyle(cssLabel);
        newGame.setFont(FontController.getTexteFont());

        explication.setStyle(cssLabel);
        explication.setFont(FontController.getTexteFont());

        pseudo.setStyle(cssLabel);
        pseudo.setFont(FontController.getTexteFont());

        tfPseudo.setStyle(cssTextField);
        tfPseudo.setFont(FontController.getTexteFont());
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
        if (!pseudo.matches("^[a-z0-9A-Z_-]+$")) {
            lblMessage.setText("Attention ! Vous avez saisi des caractères invalides.");
            return;
        }

        PlayerLogin manager = PlayerLogin.getInstance();
        if (manager.usernameExists(pseudo)) {
            lblMessage.setText("Pseudo déjà pris, choisissez-en un autre.");
            return;
        }


        Player newPlayer = new Player(pseudo);
        boolean ok = manager.addPlayer(newPlayer);
        if (!ok) {
            lblMessage.setText("Impossible de créer le compte. Réessayez.");
            return;
        }

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ChooseSkinView chooseSkinView = new ChooseSkinView();
        ChooseSkinController controller = chooseSkinView.show(stage);
        controller.setPlayer(newPlayer);
    }
}


package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.PlayerLogin;
import fr.univlille.iut.sae.labyrinthe.view.StartProgressiveView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    @FXML private Label lblMessage, title, newGame, explication, pseudo, lblCharacter;
    @FXML private Button btnGoHome, btnConfirmer;
    @FXML private BorderPane paneGeneral;
    @FXML private ComboBox<String> cbCharacters;

    private final String[] characterImages = {
        "/fr/univlille/iut/sae/labyrinthe/asset/player/player.png",
        "/fr/univlille/iut/sae/labyrinthe/asset/player/player2.png"
    };

    private String cssButton =  "-fx-font-family : 'Comic Sans MS';" +
                                "-fx-font-size: 19px;" +
                                "-fx-background-color: #404F39;" +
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
                        + "-fx-border-radius: 10px;";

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
        btnGoHome.setStyle(cssButton);

        title.setStyle(cssTitre);

        lblMessage.setStyle(cssLabel);
        newGame.setStyle(cssLabel);
        explication.setStyle(cssLabel);
        pseudo.setStyle(cssLabel);
        lblCharacter.setStyle(cssLabel);
        tfPseudo.setStyle(cssTextField);
        cbCharacters.setStyle(cssTextField);

        newGame.setFont(FontController.getSourGummy(20));

    cbCharacters.getItems().addAll(characterImages);
    cbCharacters.setCellFactory(param -> new ListCell<>() {
        private final ImageView imageView = new ImageView();

        @Override
        protected void updateItem(String item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setGraphic(null);
            } else {
                imageView.setImage(new Image(item));
                imageView.setFitWidth(50);
                imageView.setFitHeight(50);
                setGraphic(imageView);
            }
        }
    });
    cbCharacters.setButtonCell(cbCharacters.getCellFactory().call(null));
    }
    
    private String getSelectedCharacterImage() {
        return cbCharacters.getValue();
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

        String selectedCharacter = getSelectedCharacterImage();
        if (selectedCharacter == null) {
            lblMessage.setText("Sélectionner un personnage.");
            return;
        }

        Player newPlayer = new Player(pseudo);
        newPlayer.setCharacterImage(selectedCharacter);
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


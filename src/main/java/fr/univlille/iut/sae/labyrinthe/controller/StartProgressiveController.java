package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.MazeProgressiveView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Contrôleur pour l'écran de démarrage du mode progression.
 * <p>
 * Permet d'afficher le pseudo du joueur connecté, de lancer la partie
 * progressive ou de se déconnecter pour revenir à l'écran d'accueil.
 * </p>
 */
public class StartProgressiveController {

    private Player player;

    @FXML
    private Label pseudoLabel, title;
    @FXML
    private Label scoreLabel; // nouveau label pour afficher le score
    @FXML
    private Button btnLancerPartie, btnDeconnexion;
    @FXML
    private BorderPane backgroundPane;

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

    /**
     * Initialise le contrôleur.
     * <p>
     * Applique le style CSS aux composants de l'interface.
     * Cette méthode est appelée automatiquement après le chargement de la vue FXML.
     * </p>
     */
    @FXML
    private void initialize() {
        backgroundPane.setStyle(cssBackground);

        title.setStyle(cssTitre);
        title.setFont(FontController.getTitleFont(36));

        pseudoLabel.setStyle(cssLabel);
        pseudoLabel.setFont(FontController.getTexteFont());

        btnDeconnexion.setStyle(cssButton);
        btnDeconnexion.setFont(FontController.getTexteFont());
        
        btnLancerPartie.setStyle(cssButton);
        btnLancerPartie.setFont(FontController.getTexteFont());

        if (scoreLabel != null) {
            scoreLabel.setStyle(cssLabel);
            try { scoreLabel.setFont(FontController.getTexteFont(14)); } catch (Exception ignored) {}
        }
    }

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
        if (scoreLabel != null) {
            // s'assurer que le score est à jour depuis l'historique
            player.updateScoreFromHistorique();
            scoreLabel.setText("Score: " + player.getScore());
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
        MazeProgressiveView.show(stage).setPlayer(this.player);;
    }
}
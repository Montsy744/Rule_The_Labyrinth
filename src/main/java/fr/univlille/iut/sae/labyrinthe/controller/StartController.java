package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.AudioPlayer;
import fr.univlille.iut.sae.labyrinthe.view.LoginView;
import fr.univlille.iut.sae.labyrinthe.view.MazeFreeView;
import fr.univlille.iut.sae.labyrinthe.view.NewProgressiveView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Contrôleur de l'écran d'accueil.
 * <p>
 * Permet à l'utilisateur de choisir entre le mode libre, le mode progression
 * ou de charger un profil existant.
 * </p>
 */
public class StartController {

    @FXML
    private Button btnModeLibre;
    @FXML
    private Button btnModeProgression;
    @FXML
    private Button btnChargerProfil;
    @FXML
    private BorderPane panePrincipal;
    @FXML
    private Label title;

    private String cssButton =  "-fx-background-color: #404F39;" +
                                "-fx-border-color: #000000;" +
                                "-fx-border-radius: 10px;" +
                                "-fx-border-width: 2px;";
    
    private AudioPlayer audioPlayer = new AudioPlayer();
    private static boolean introJouee = false;

    /**
     * Initialise le contrôleur.
     * <p>
     * Applique le style CSS aux boutons et aux composants de l'interface.
     * Cette méthode est appelée automatiquement après le chargement de la vue FXML.
     * </p>
     */                            
    @FXML
    private void initialize() {
        if(!introJouee){
            audioPlayer.stopAndPlay("intro.mp3");
            introJouee = true;
        }
        
        panePrincipal.setStyle("-fx-background-color: #0D0E0D;"
                                + "-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/fondAcceuil.jpg');"
                                + "-fx-background-repeat: no-repeat;"
                                + "-fx-background-position: center top;"
                                + "-fx-background-size: cover;");

        title.setStyle("-fx-text-fill: #425239;"
                        + "-fx-background-color: rgba(3, 27, 15, 0.6);"
                        + "-fx-border-color: #425239;"
                        +"-fx-border-width: 5px;"
                        + "-fx-border-radius: 10px;"
                        + "-fx-padding: 10px 100px;");
        title.setFont(FontController.getTitleFont(36));
                        
        
        btnChargerProfil.setStyle(cssButton);
        btnChargerProfil.setFont(FontController.getTexteFont());
        
        btnModeLibre.setStyle(cssButton);
        btnModeLibre.setFont(FontController.getTexteFont());
        
        btnModeProgression.setStyle(cssButton);
        btnModeProgression.setFont(FontController.getTexteFont());
    }

    /**
     * Permet de passer au mode libre.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goModeLibre(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        MazeFreeView MazeFree = new MazeFreeView();
        MazeFree.show(stage);
    }

    /**
     * Permet de passer au mode progression.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goModeProgression(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        NewProgressiveView progressiveView = new NewProgressiveView();
        progressiveView.show(stage);
    }

    /**
     * Permet de charger un profil utilisateur.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goChargerProfil(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        LoginView loginView = new LoginView();
        loginView.show(stage);
    }
}
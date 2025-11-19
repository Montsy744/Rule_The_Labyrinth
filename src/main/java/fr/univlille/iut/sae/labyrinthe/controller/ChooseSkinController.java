package fr.univlille.iut.sae.labyrinthe.controller;

import java.util.HashMap;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.StartProgressiveView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ChooseSkinController {
    
    @FXML
    private BorderPane paneGeneral;
    @FXML
    private StackPane pane1, pane2, pane3;
    @FXML
    private Button btnPlay;
    @FXML
    private HBox footer;
    @FXML
    private RadioButton rbPlayer1, rbPlayer2, rbPlayer3;
    @FXML
    private Label labelChooseSkin;

    private Player player;
    private HashMap<RadioButton, String> rbToPath = new HashMap<>();

    @FXML
    public void initialize() {
        ajoutStyleSheet();

        rbToPath.put(rbPlayer1, "player1.png");
        rbToPath.put(rbPlayer2, "player2.png");
        rbToPath.put(rbPlayer3, "player3.png");

        rbPlayer1.setSelected(true); //le premier rb est séléctionner par deffaut

        pane1.setOnMouseClicked(event -> {
            rbPlayer1.setSelected(true);
        });

        pane2.setOnMouseClicked(event -> {
            rbPlayer2.setSelected(true);
        });

        pane3.setOnMouseClicked(event -> {
            rbPlayer3.setSelected(true);
        });

        dessinerPlayer();

    }

    public void dessinerPlayer() {
        // Nettoyer les StackPane avant d'ajouter les images
        pane1.getChildren().clear();
        pane2.getChildren().clear();
        pane3.getChildren().clear();

        // Créer les ImageView pour chaque skin
        ImageView img1 = new ImageView(
            new Image(getClass().getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/asset/player/player1.png"))
        );
        ImageView img2 = new ImageView(
            new Image(getClass().getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/asset/player/player2.png"))
        );
        ImageView img3 = new ImageView(
            new Image(getClass().getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/asset/player/player3.png"))
        );

        // Ajuster la taille des aperçus
        img1.setFitWidth(80);
        img1.setFitHeight(80);
        img2.setFitWidth(80);
        img2.setFitHeight(80);
        img3.setFitWidth(80);
        img3.setFitHeight(80);

        // Ajouter les images dans les StackPane
        pane1.getChildren().add(img1);
        pane2.getChildren().add(img2);
        pane3.getChildren().add(img3);
    }

    /**
     * Définit le joueur actuel.
     * 
     * @param player le joueur à définir
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    @FXML
    public void goPlay(ActionEvent event) throws Exception {
        RadioButton selectedRb = (RadioButton) rbPlayer1.getToggleGroup().getSelectedToggle();
        
        if (selectedRb != null && player != null) {
            String selectedSkin = rbToPath.get(selectedRb);
            player.setCharacterImage(selectedSkin);
        }

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartProgressiveView startProgressiveView = new StartProgressiveView();
        StartProgressiveController controller = startProgressiveView.show(stage);
        controller.setPlayer(this.player);
    }

    private void ajoutStyleSheet() {
        String backgroundCss = "-fx-background-color: #0D0E0D;" +
                                "-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/patternSheika.png');" +
                                "-fx-background-repeat: no-repeat;" +
                                "-fx-background-position: center top;" +
                                "-fx-background-size: cover;";
        
        String cssButton =  "-fx-background-color: #404F39;" +
                            "-fx-border-color: #000000;" +
                            "-fx-border-radius: 10px;" +
                            "-fx-border-width: 2px;" +
                            "-fx-text-fill: #FFFFFF;";

        String wallCss = "-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/patternMurPierre.png');"
                        + "-fx-background-position: center;"
                        + "-fx-background-size: cover;"
                        + "-fx-border-radius : 10px;";

        String stackPaneCss ="-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/parchemin.png');"
                            + "-fx-background-position: center;"
                            + "-fx-background-size: cover;";
        
        String titleCss = "-fx-text-fill: #425239;"
                        + "-fx-background-color: rgba(3, 27, 15, 0.6);"
                        + "-fx-border-color: #425239;"
                        + "-fx-border-width: 5px;"
                        + "-fx-border-radius: 10px;"
                        + "-fx-padding: 10px 100px;";

        paneGeneral.setStyle(backgroundCss);
        pane1.setStyle(stackPaneCss);
        pane2.setStyle(stackPaneCss);
        pane3.setStyle(stackPaneCss);


        btnPlay.setStyle(cssButton);
        btnPlay.setFont(FontController.getTexteFont());

        footer.setStyle(wallCss);
        labelChooseSkin.setStyle(titleCss);
        labelChooseSkin.setFont(FontController.getTitleFont(36));
    }
}

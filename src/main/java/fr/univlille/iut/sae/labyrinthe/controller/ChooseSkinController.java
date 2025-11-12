package fr.univlille.iut.sae.labyrinthe.controller;

import java.util.HashMap;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.StartProgressiveView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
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

    private Player player;
    private HashMap<RadioButton, String> rbToPath = new HashMap<>();

    @FXML
    public void initialize() {
        ajoutStyleSheet();

        rbToPath.put(rbPlayer1, "/fr/univlille/iut/sae/labyrinthe/asset/player/player1.png");
        rbToPath.put(rbPlayer2, "/fr/univlille/iut/sae/labyrinthe/asset/player/player2.png");
        rbToPath.put(rbPlayer3, "/fr/univlille/iut/sae/labyrinthe/asset/player/player3.png");

        rbPlayer1.setSelected(true); //le premier rb est séléctionner par deffaut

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
        
        String cssButton =  "-fx-font-family : 'Comic Sans MS';" +
                            "-fx-font-size: 19px;" +
                            "-fx-background-color: #404F39;" +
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

        paneGeneral.setStyle(backgroundCss);
        pane1.setStyle(stackPaneCss);
        pane2.setStyle(stackPaneCss);
        pane3.setStyle(stackPaneCss);
        btnPlay.setStyle(cssButton);
        footer.setStyle(wallCss);
    }
}

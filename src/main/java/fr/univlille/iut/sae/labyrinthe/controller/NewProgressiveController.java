package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.StartProgressiveView;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NewProgressiveController {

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

    /*
     * todo :
     * il y a un Textfield "pseudo", il faut l'utiliser pour créer un joueur grâce à ce pseudo
     * il faut aussi afficher ce pseudo dans la page suivante (StartProgressive)
     */
}

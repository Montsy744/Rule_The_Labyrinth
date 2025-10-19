package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class MazeFreeController {

    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    /*
     * todo :
     * - bouton changer taille avec les textfield "tfX" et "tfY"
     * - bouton générer 
     * 
     * - possibilité de combiner les 2 boutons pour que ça soit + joli
     */
}

package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewFX;

public class MazeProgressiveController {

    @FXML
    private Button btnChangeNiv;

    @FXML
    private Button btnChangeDiff;

    @FXML
    private StackPane gameArea;
    
    private Maze model;
    private MazeViewFX vue;

    private int width = 20, height = 20, percentWall = 50;
    private GenerationType type = GenerationType.PATH_MERGING;

    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    @FXML //lancement automatique au chargement du FXML
    public void initialize() { 
        this.model = new Maze(this.percentWall, this.width, this.height, this.type); 
        this.vue = new MazeViewFX(model); 
        // Ajout de la vue dans le StackPane 
        this.gameArea.getChildren().add(vue); 
    }

    /*@FXML
    public void changeNiveau(ActionEvent event) throws Exception {
        
    }

    @FXML
    public void changeDiff(ActionEvent event) throws Exception {
        
    }*/
}

package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewFX;

public class MazeFreeController {
    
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

    @FXML public void initialize() { 
        this.model = new Maze(this.percentWall, this.width, this.height, this.type); 
        this.vue = new MazeViewFX(model); 
        // Ajout de la vue dans le StackPane 
        this.gameArea.getChildren().add(vue); 
    }

    /*
     * todo :
     * - bouton changer taille avec les textfield "tfX" et "tfY"
     * - bouton générer 
     * 
     * - possibilité de combiner les 2 boutons pour que ça soit + joli
     */
}

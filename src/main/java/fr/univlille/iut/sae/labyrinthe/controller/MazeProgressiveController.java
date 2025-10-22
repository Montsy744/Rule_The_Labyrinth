package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Step;
import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewFX;

public class MazeProgressiveController {

    @FXML
    private Button btnChangeNiv;

    @FXML
    private Button btnChangeDiff;

    @FXML
    private StackPane gameArea;

    @FXML
    private Label txtNomEtape, statusLabel;

    private Player player;
    private Maze model;
    private MazeViewFX vue;

    private GenerationType type = GenerationType.PATH_MERGING;
    private Step actualStep;

    public void setPlayer(Player player) {
        this.player = player;

        //code a lancer automatiquement a chaque changement de player
        this.actualStep = this.player.getMaxEtape();
        this.model = new Maze(this.actualStep.getPercentWall(), this.actualStep.getWidth(), this.actualStep.getHeight(), this.type); 
        this.vue = new MazeViewFX(model); 
        // Ajout de la vue dans le StackPane 
        this.gameArea.getChildren().add(vue); 
        this.txtNomEtape.setText("Etape actuel : "+ this.actualStep.getToString());
    }

    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    @FXML //lancement automatique au chargement du FXML
    public void initialize() {
        
    }

    @FXML
    public void changeNiveau(ActionEvent event) throws Exception {
        
    }

    
    public void genererNewMaze() {
        try {
            int percentWall = this.actualStep.getPercentWall();
            int width = this.actualStep.getWidth();
            int heigth = this.actualStep.getHeight();

            this.model = new Maze (percentWall, width, heigth, this.type);
            this.vue = new MazeViewFX(model); 
            this.gameArea.getChildren().add(vue); 
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
    }
}

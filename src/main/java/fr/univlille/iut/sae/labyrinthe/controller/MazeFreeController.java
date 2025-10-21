package fr.univlille.iut.sae.labyrinthe.controller;

import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;

import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewFX;

public class MazeFreeController {
    
    @FXML
    private StackPane gameArea;
    @FXML
    private TextField tfX;
    @FXML
    private TextField tfY;
    @FXML
    private Label statusLabel;
    @FXML 
    private BorderPane gamePane;
    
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

        // Lambda pour détecter les touches pressées
        gameArea.setOnKeyPressed(e -> {
            KeyCode key = e.getCode();
            if(key == KeyCode.Z || key == KeyCode.UP ) {
                this.model.getPlayer().moveUp();
                this.vue.dessiner();
            }
            if(key == KeyCode.Q || key == KeyCode.RIGHT) {
                this.model.getPlayer().moveRight();
                this.vue.dessiner();
            }
            if(key == KeyCode.S || key == KeyCode.DOWN) {
                this.model.getPlayer().moveDown();
                this.vue.dessiner();
            }
            if(key == KeyCode.D || key == KeyCode.LEFT) {
                this.model.getPlayer().moveLeft();
                this.vue.dessiner();
            }

        });

         //Donner le focus au stack pane pour la pression des touche
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
            
        // Redonner le focus au gameArea quand on clique dessus
        gameArea.setOnMouseClicked(e -> gameArea.requestFocus());
    }

    /*
     * todo :
     * - bouton changer taille avec les textfield "tfX" et "tfY"
     * - bouton générer 
     * 
     * - possibilité de combiner les 2 boutons pour que ça soit + joli
     */
    @FXML
    public void genererNewMaze() {
        try {
            if (!this.tfX.getText().isEmpty()) {
                this.width = Integer.parseInt(this.tfX.getText());
            }
            if (!this.tfY.getText().isEmpty()) {
                this.height = Integer.parseInt(this.tfY.getText());
            }
            
            this.model = new Maze(this.percentWall, this.width, this.height, this.type);
            this.vue = new MazeViewFX(model);

            this.gameArea.getChildren().clear();
            this.gameArea.getChildren().add(vue); 
        } catch (NumberFormatException e){
            statusLabel.setText("Veuillez entrez des nombres valides");
        }


    }
}

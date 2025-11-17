package fr.univlille.iut.sae.labyrinthe.controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Obstacle;
import fr.univlille.iut.sae.labyrinthe.model.AudioPlayer;
import fr.univlille.iut.sae.labyrinthe.model.Position;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewFX;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewWindowFX;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewMapFX;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos; // Import inutilisé après correction
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority; // Import inutilisé après correction
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Contrôleur pour le mode "Libre" du labyrinthe.
 * <p>
 * Permet de générer un labyrinthe libre, déplacer le joueur,
 * afficher des messages de collision, et gérer la vue principale et la vue
 * fenêtrée.
 * </p>
 */
public class MazeFreeController {

    @FXML
    private StackPane gameArea, windowVue, mapSpace;
    @FXML
    private TextField tfX, tfY, tfP;
    @FXML
    private Label statusLabel;
    @FXML
    private BorderPane gamePane;
    @FXML
    private CheckBox checkWindowVue, checkVueMap;
    @FXML
    private Label checkVueMapLabel, checkWindowVueLabel;
    @FXML
    private VBox conrolPane;
    @FXML
    private Label labelP, labelX, labelY;
    @FXML
    private Button btnGoHome, btnGenerer;
    @FXML
    private HBox containerLabel; // Cet élément est utilisé pour les HBox.hgrow="ALWAYS"
    @FXML
    private Label timerLabel;

    private Maze model;
    private MazeViewFX vue;
    private MazeViewWindowFX vueWindow;
    private MazeViewMapFX vueMap;
    private int width = 20, height = 20, percentWall = 100; // valeur par defaut
    private GenerationType type = GenerationType.PATH_MERGING;

    private int hitCount = 0;

    // pour les phrases du csv
    private List<String> phrases = new ArrayList<>();
    private Random random = new Random();

    private boolean isVueWindow;

    private Player player = new Player("playerFree");

    private boolean movementBlocked = false;

    // pour les fichiers audio (facts aléatoires)
    private AudioPlayer audioPlayer = new AudioPlayer();

    // Pour le timer
    private Timeline timer;
    private int temps = 0;

    /**
     * Retourne à l'écran d'accueil.
     * * @param event l'événement déclenché par le bouton
     * 
     * @throws Exception si la vue d'accueil ne peut pas être chargée
     */
    @FXML
    public void goHome(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    /**
     * Initialisation du contrôleur.
     * <p>
     * Configure la vue, le modèle, les listeners clavier et la vue fenêtrée.
     * Charge également les phrases aléatoires pour les collisions.
     * </p>
     */
    @FXML
    public void initialize() {
        ajoutCss();
        chargerPhrases(); // charge les phrases de colision

        player.setCharacterImage("player1.png");

        // Crée le modèle par défaut + la vue
        this.model = new Maze(this.percentWall, this.width / 2, this.height / 2, this.player, this.type);
        this.vue = new MazeViewFX(model);

        // Ajout de la vue dans le StackPane
        this.gameArea.getChildren().clear();
        this.gameArea.getChildren().add(vue);

        // Très important : rendre le conteneur focusable et lui donner le focus
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
        // Reprendre le focus si on clique dans la zone de jeu
        gameArea.setOnMouseClicked(e -> gameArea.requestFocus());

        var btnGoHome = gamePane.lookup("#btnGoHome");
        if (btnGoHome != null)
            btnGoHome.setFocusTraversable(false);
        var btnGenerer = gamePane.lookup("#btnGenerer");
        if (btnGenerer != null)
            btnGenerer.setFocusTraversable(false);

        gameArea.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            KeyCode code = e.getCode();
            if (code == KeyCode.Z || code == KeyCode.UP) {
                tryMove(0, -1, this.isVueWindow);
            } else if (code == KeyCode.S || code == KeyCode.DOWN) {
                tryMove(0, 1, this.isVueWindow);
            } else if (code == KeyCode.Q || code == KeyCode.LEFT) {
                tryMove(-1, 0, this.isVueWindow);
            } else if (code == KeyCode.D || code == KeyCode.RIGHT) {
                tryMove(1, 0, this.isVueWindow);
            } else if (code == KeyCode.F) {
                audioPlayer.playRandomFact();
            } else {
                return;
            }
            e.consume(); // empêche le focus de descendre sur les boutons
        });

        // --- CORRECTION DU DÉCALAGE ---
        // 1. On ne crée plus de HBox wrapper.
        // 2. On masque la carte interne au démarrage (mapSpace reste pour l'espace).
        windowVue.setVisible(false);
        windowVue.setManaged(false);

        // On écoute les changements de l'état du CheckBox
        checkWindowVue.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {// Si coché, on rend le StackPane visible
                checkWindowVue.setSelected(true);
                checkVueMap.setSelected(false);

                // CORRECTION : On manipule windowVue, pas le wrapper. mapSpace maintient
                // l'espace.
                windowVue.setVisible(newValue);
                windowVue.setManaged(newValue); // Permet de libérer ou réserver l'espace dans le layout

                gameArea.getChildren().clear();

                // Supprimer les observers
                if (this.vue != null) {
                    this.model.removeObserver(this.vue);
                }
                if (this.vueWindow != null) {
                    this.model.removeObserver(this.vueWindow);
                }
                if (this.vueMap != null) {
                    this.model.removeObserver(this.vueMap);
                }

                this.vue = new MazeViewFX(model, true);
                this.gameArea.getChildren().add(vue);
                this.vueWindow = new MazeViewWindowFX(model, windowVue);
                this.vueWindow.update();
                this.isVueWindow = true;
            } else { // Si décoché
                checkWindowVue.setSelected(false);

                // CORRECTION : On manipule windowVue.
                windowVue.setVisible(false);
                windowVue.setManaged(false); // Libère l'espace du contenu de la carte
                gameArea.getChildren().clear();

                // Supprimer les observers
                if (this.vue != null) {
                    this.model.removeObserver(this.vue);
                }
                if (this.vueWindow != null) {
                    this.model.removeObserver(this.vueWindow);
                }
                if (this.vueMap != null) {
                    this.model.removeObserver(this.vueMap);
                }

                this.vue = new MazeViewFX(model);
                this.gameArea.getChildren().add(vue);

                this.vueWindow = null;
                this.isVueWindow = false;
            }
            this.gameArea.requestFocus();
        });

        checkVueMap.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {// Si coché, on rend le StackPane visible
                checkWindowVue.setSelected(false);
                checkVueMap.setSelected(true);

                // S'assurer que la vue fenêtre est masquée si on active la vue carte
                windowVue.setVisible(false);
                windowVue.setManaged(false);

                gameArea.getChildren().clear();

                // Supprimer les observers
                if (this.vue != null) {
                    this.model.removeObserver(this.vue);
                }
                if (this.vueWindow != null) {
                    this.model.removeObserver(this.vueWindow);
                }
                if (this.vueMap != null) {
                    this.model.removeObserver(this.vueMap);
                }

                this.vueMap = new MazeViewMapFX(model);
                this.gameArea.getChildren().add(vueMap);

                this.vueWindow = null;
                this.isVueWindow = false;

            } else { // Si décoché
                checkWindowVue.setSelected(false);
                checkVueMap.setSelected(false);

                // S'assurer que la vue fenêtre est masquée si on revient à la vue normale
                windowVue.setVisible(false);
                windowVue.setManaged(false);

                gameArea.getChildren().clear();

                // Supprimer les observers
                if (this.vue != null) {
                    this.model.removeObserver(this.vue);
                }
                if (this.vueWindow != null) {
                    this.model.removeObserver(this.vueWindow);
                }
                if (this.vueMap != null) {
                    this.model.removeObserver(this.vueMap);
                }

                this.vue = new MazeViewFX(model);
                this.gameArea.getChildren().add(vue);
                this.vueWindow = null;
                this.isVueWindow = false;
            }
            this.gameArea.requestFocus();

        });

        startTimer();
    }

    /**
     * Vérifie si une position donnée correspond à un mur dans le labyrinthe.
     * * @param x la coordonnée x de la position
     * 
     * @param y la coordonnée y de la position
     * @return true si la position est un mur, false sinon
     */
    private boolean isWall(int x, int y) {
        if (y < 0 || y >= model.getHeight() || x < 0 || x >= model.getWidth())
            return true;
        return Cellule.WALL_TYPE.equals(model.getGrid()[y][x].getType());
    }

    /**
     * Tente de déplacer le joueur dans une direction donnée.
     * <p>
     * Si le déplacement est possible, met à jour la position du joueur et la vue.
     * Si le déplacement est bloqué par un mur, affiche un message approprié.
     * </p>
     * * @param dx déplacement en x
     * 
     * @param dy       déplacement en y
     * @param isWindow indique si la vue en mode fenêtre est activée
     */
    private void tryMove(int dx, int dy, boolean isWindow) {
        if (movementBlocked) {
            return;
        }

        int cx = model.getPlayer().getX();
        int cy = model.getPlayer().getY();
        int nx = cx + dx;
        int ny = cy + dy;

        // Vérifier si c'est un mur classique
        if (isWall(nx, ny)) {
            if (hitCount == 20) {
                statusLabel.setText("Non mais la t'abuse frérot c'est un mur tu vas pas passer");
                ++hitCount;
            } else {
                ++hitCount;
                changerMessage();
            }
            return;
        }

        Position newPos = new Position(nx, ny);

        // Vérifier s'il y a un obstacle
        Obstacle obstacle = model.getObstacleAt(newPos);
        if (obstacle != null && !obstacle.isTraversed()) {
            if (obstacle.canTraverse(model.getPlayer().getInventory())) {
                // Le joueur peut passer !
                obstacle.setTraversed(true);
                statusLabel.setText(" Vous utilisez " +
                        obstacle.getType().getRequiredItem().getName() +
                        " pour traverser " +
                        obstacle.getType().getName());
                // Déplacement effectué
                model.getPlayer().seDeplacer(nx, ny);
            } else {
                // Le joueur n'a pas l'item requis
                statusLabel.setText(" Vous avez besoin de : " +
                        obstacle.getType().getRequiredItem().getName() +
                        " pour traverser " +
                        obstacle.getType().getName());
                return; // Bloque le déplacement
            }
        } else {
            // Déplacement normal (pas d'obstacle ou obstacle déjà traversé)
            model.getPlayer().seDeplacer(nx, ny);
            statusLabel.setText("");
        }

        // Vérifier s'il y a un item à ramasser
        Item item = model.getItemAt(newPos);
        if (item != null && !item.isCollected()) {
            model.getPlayer().collectItem(item);
            statusLabel.setText(" Item collecté : " + item.getType().getName() + " " + item.getType().getSymbol());
        }

        hitCount = 0;
        checkWin();
    }

    /**
     * Vérifie si le joueur a atteint la fin du labyrinthe.
     * Si gagné, affiche un message
     */
    private void checkWin() {
        int x = model.getPlayer().getX();
        int y = model.getPlayer().getY();
        if (Cellule.END_TYPE.equals(model.getGrid()[y][x].getType())) {
            movementBlocked = true;
            String msgWin = "GAGNÉ ! Labyrinthe complété en";

            int minutes = temps / 60;
            if (minutes >= 120) {
                msgWin = msgWin  + " " + minutes + " minutes";
            } else if (minutes >= 60) {
                msgWin = msgWin  + " " + minutes + " minute"; // 1 minute
            }
            
            int secondes = temps % 60;
            if (secondes > 1) {
                msgWin = msgWin + " " + secondes + " secondes";
            } else if (secondes == 1) {
                msgWin = msgWin + " " + secondes + " seconde";
            }

            if(temps == 0) {
                msgWin = "Bah, 0 secondes? Faudrait agrandir le labyrinthe nan?";
            }

            statusLabel.setText(msgWin);
            timer.stop();
        }

        int min = temps / 60;
        int sec = temps % 60;
    }

    /**
     * Génère un nouveau labyrinthe selon les valeurs saisies par l'utilisateur.
     * Vérifie la validité des entrées avant génération.
     */
    @FXML
    public void genererNewMaze() {
        try {
            if (this.tfY.getText().isEmpty()) {
                this.height = 20; // valeur par défaut
            } else {
                this.height = Integer.parseInt(this.tfY.getText());
            }

            if (this.tfX.getText().isEmpty()) {
                this.width = 20; // valeur par défaut
            } else {
                this.width = Integer.parseInt(this.tfX.getText());
            }

            if (this.tfP.getText().isEmpty()) {
                this.percentWall = 100; // valeur par défaut
            } else {
                this.percentWall = Integer.parseInt(this.tfP.getText());
            }

            if (this.width <= 4 || this.height <= 4) {
                statusLabel.setText("Les valeurs de X et Y doivent être supérieures à 4 pour générer un labyrinthe.");
                return;
            } else if (this.percentWall > 100 || this.percentWall < 0) {
                statusLabel
                        .setText("La valeur du pourcentage ne peut pas être supérieure à 100 ni être inférieure a 0");
                return;
            } else if (this.width > 300 || this.height > 125) {
                statusLabel.setText("Tu as rajouté un chiffre sans faire exprès ou tu essaies de casser le code?");
                return;
            }

            if (this.vue != null) {
                this.model.removeObserver(this.vue);
            }
            if (this.vueWindow != null) {
                this.model.removeObserver(this.vueWindow);
            }

            this.model = new Maze(this.percentWall, this.width / 2, this.height / 2, this.player, this.type);
            this.gameArea.getChildren().clear();
            statusLabel.setText("Génération ...");
            if (checkVueMap.isSelected()) {
                // Si la vue carte est sélectionnée, on s'assure que la vue fenêtre est masquée
                windowVue.setVisible(false);
                windowVue.setManaged(false);

                this.vueMap = new MazeViewMapFX(model);
                this.gameArea.getChildren().add(vueMap);
                statusLabel.setText("Bon courage a toi aventurier");
            } else {
                statusLabel.setText("Bon courage a toi aventurier");
                this.vue = new MazeViewFX(model, this.isVueWindow);
                if (isVueWindow) {
                    // Si c'est la vue fenêtre, on l'affiche
                    windowVue.setVisible(true);
                    windowVue.setManaged(true);
                    this.vueWindow = new MazeViewWindowFX(model, windowVue);
                    this.vueWindow.update();
                } else {
                    // Si aucune vue spéciale, on s'assure qu'elle est masquée
                    windowVue.setVisible(false);
                    windowVue.setManaged(false);
                }
                this.gameArea.getChildren().add(vue);
            }
            startTimer();

        } catch (NumberFormatException e) {
            statusLabel.setText("Veuillez entrez des nombres valides pour générer un labyrinthe.");
            movementBlocked = false;
        }

        movementBlocked = false;
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
    }

    /** Change le message affiché lors d'une collision */
    public void changerMessage() {
        afficherPhraseAleatoire();
    }

    /** Affiche une phrase aléatoire de collision */
    private void afficherPhraseAleatoire() {
        if (!phrases.isEmpty()) {
            String phraseAleatoire = phrases.get(random.nextInt(phrases.size()));
            statusLabel.setText(phraseAleatoire);
        }
    }

    /** Charge les phrases de collisions depuis le fichier CSV */
    private void chargerPhrases() {
        try {
            // Charger depuis resources
            InputStream is = getClass().getResourceAsStream("/fr/univlille/iut/sae/labyrinthe/view/phraseColision.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            String ligne;

            while ((ligne = reader.readLine()) != null) {
                ligne = ligne.trim();
                if (!ligne.isEmpty()) {
                    phrases.add(ligne);
                }
            }
            reader.close();

        } catch (Exception e) {
            System.err.println("Erreur chargement phrases: " + e.getMessage());
            // Phrases par défaut en cas d'erreur
            phrases.add("Aïe !");

        }
    }

    /** Applique le style CSS aux composants de l'interface */
    public void ajoutCss() {
        // ... (Styles CSS non modifiés) ...
        String cssButton = "-fx-background-color: #404F39;" +
                "-fx-border-color: #68603B;" +
                "-fx-text-fill: #ffffff;" +
                "-fx-border-width: 2px;";

        this.gameArea.setStyle(
                "-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/patternSheika.png');"
                        + "-fx-background-position: center;"
                        + "-fx-background-size: cover;"
                        + "-fx-border-radius : 10px;");

        this.conrolPane
                .setStyle("-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/patternMurPierre.png');"
                        + "-fx-background-position: center;"
                        + "-fx-background-size: cover;"
                        + "-fx-border-radius : 10px;");

        this.windowVue.setStyle("-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/parchemin.png');"
                + "-fx-background-position: center;"
                + "-fx-background-size: cover;");

        this.statusLabel.setStyle("-fx-text-fill: #ffffff;"
                + "-fx-padding: 10px 35px 10px 35px;  /* haut, droite, bas, gauche */");
        statusLabel.setFont(FontController.getTexteFont());

        this.labelP.setStyle("-fx-text-fill: #ffffff;");
        labelP.setFont(FontController.getTexteFont());

        this.labelX.setStyle("-fx-text-fill: #ffffff;");
        labelX.setFont(FontController.getTexteFont());

        this.labelY.setStyle("-fx-text-fill: #ffffff;");
        labelY.setFont(FontController.getTexteFont());

        this.checkWindowVueLabel.setStyle("-fx-text-fill: #ffffff;");
        // this.checkVueMapLabel.setFont(FontController.getTexteFont()); // Doublon
        // corrigé

        this.checkVueMapLabel.setStyle("-fx-text-fill: #ffffff;");
        this.checkWindowVueLabel.setFont(FontController.getTexteFont());

        this.btnGenerer.setStyle(cssButton);
        btnGenerer.setFont(FontController.getTexteFont());

        this.btnGoHome.setStyle(cssButton);
        btnGoHome.setFont(FontController.getTexteFont());

        this.timerLabel.setStyle("-fx-text-fill: #ffffff;");
        this.timerLabel.setFont(FontController.getTexteFont());

        this.checkVueMapLabel.setFont(FontController.getTexteFont());
    }

    private void updateTimerLabel() {
        int min = temps / 60;
        int sec = temps % 60;
        timerLabel.setText(String.format("%02d:%02d", min, sec));
    }

    private void startTimer() {
        if (timer != null)
            timer.stop();

        temps = 0;
        timerLabel.setText("00:00");

        timer = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    temps++;
                    updateTimerLabel();

                 // Jouer le fichier audio toutes les minutes
                if (temps % 20 == 0 && 
                    random.nextInt(3) == 0) {
                    audioPlayer.playRandomFact();
                }
                }));

        timer.setCycleCount(Animation.INDEFINITE);
        timer.play();
    }

}
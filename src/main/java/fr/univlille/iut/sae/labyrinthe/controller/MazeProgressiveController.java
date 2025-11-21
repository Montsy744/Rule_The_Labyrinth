package fr.univlille.iut.sae.labyrinthe.controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Obstacle;
import fr.univlille.iut.sae.labyrinthe.model.AudioPlayer;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.PlayerLogin;
import fr.univlille.iut.sae.labyrinthe.model.Position;
import fr.univlille.iut.sae.labyrinthe.model.Step;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewFX;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewWindowFX;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewMapFX;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Contrôleur pour le mode "Progressif" du labyrinthe.
 * <p>
 * Permet au joueur de progresser à travers plusieurs étapes (steps) de difficulté croissante.
 * Gère la sélection du niveau et la progression du joueur, la vue principale et la vue fenêtrée.
 * </p>
 */
public class MazeProgressiveController {

    @FXML
    private RadioButton rbS1Easy, rbS1Medium, rbS1Hard;
    @FXML
    private RadioButton rbS2Easy, rbS2Medium, rbS2Hard;
    @FXML
    private RadioButton rbS3Easy, rbS3Medium, rbS3Hard;
    @FXML
    private RadioButton rbS4Easy, rbS4Medium, rbS4Hard;
    @FXML
    private RadioButton rbS5Easy, rbS5Medium, rbS5Hard;
    @FXML
    private RadioButton rbS6Easy, rbS6Medium, rbS6Hard;
    @FXML
    private Button btnChangeDiff;
    @FXML
    private VBox conrolPane;
    @FXML
    private Button btnChangeNiv;
    @FXML
    private Button btnGoHome;
    @FXML
    private Label easy, medium, hard;
    @FXML
    private Label stepUn,stepDeux,stepTrois,stepQuatre,stepCinq,stepSix;
    @FXML 
    private StackPane windowVue, gameArea;
    @FXML
    private Label txtNomEtape, statusLabel, selectedLevelLabel;
    @FXML
    private Label timerLabel;
    @FXML
    private Label fixTimerLabel;
    @FXML
    private Label playerScoreLabel; // Affiche le score du joueur

    private int hitCount = 0;

    private boolean isVueWindow = false;

    private String defaultStatusText;

    private String cssLabel = "-fx-text-fill: #FFFFFF;";
    
    //pour la génération des phrases de colisions avec un mur stocké dans le csv
    private List<String> phrases = new ArrayList<>();
    private Random random = new Random();

    private Player player;
    private Maze model;
    private MazeViewFX vue;
    private MazeViewWindowFX vueWindow;

    private GenerationType type = GenerationType.PATH_MERGING;


    private Step currentStep = Step.STEP1_EASY;
    private Step pendingStep = currentStep;
    private final Map<RadioButton, Step> rbToStep = new HashMap<>();

    private boolean movementBlocked = false;

    // pour les fichiers audio (facts aléatoires)
    private AudioPlayer audioPlayer = new AudioPlayer();
    
    // Pour le timer
    private Timeline timer;
    private int temps = 0;

    /**
     * Applique les verrous/déverrouillage des étapes selon la progression du joueur.
     */
    private void applyLocks() {
        int hist = highestCompletedStepFromHistorique();
        int unlocked = 1;
        for(int i = 1; i<=5; i++){
            if (hist >= i) unlocked = i + 1; // au moins un stepi fini -> stepi+1 débloqué
        }

        if (rbS1Easy   != null) rbS1Easy.setDisable(false);
        if (rbS1Medium != null) rbS1Medium.setDisable(false);
        if (rbS1Hard   != null) rbS1Hard.setDisable(false);

        boolean s2 = unlocked >= 2;
        if (rbS2Easy   != null) { rbS2Easy.setDisable(!s2);   if (s2) { rbS2Easy.setOpacity(1);   rbS2Easy.setMouseTransparent(false); } }
        if (rbS2Medium != null) { rbS2Medium.setDisable(!s2); if (s2) { rbS2Medium.setOpacity(1); rbS2Medium.setMouseTransparent(false); } }
        if (rbS2Hard   != null) { rbS2Hard.setDisable(!s2);   if (s2) { rbS2Hard.setOpacity(1);   rbS2Hard.setMouseTransparent(false); } }

        boolean s3 = unlocked >= 3;
        if (rbS3Easy   != null) { rbS3Easy.setDisable(!s3);   if (s3) { rbS3Easy.setOpacity(1);   rbS3Easy.setMouseTransparent(false); } }
        if (rbS3Medium != null) { rbS3Medium.setDisable(!s3); if (s3) { rbS3Medium.setOpacity(1); rbS3Medium.setMouseTransparent(false); } }
        if (rbS3Hard   != null) { rbS3Hard.setDisable(!s3);   if (s3) { rbS3Hard.setOpacity(1);   rbS3Hard.setMouseTransparent(false); } }

        boolean s4 = unlocked >= 4;
        if (rbS4Easy   != null) { rbS4Easy.setDisable(!s4);   if (s4) { rbS4Easy.setOpacity(1);   rbS4Easy.setMouseTransparent(false); } }
        if (rbS4Medium != null) { rbS4Medium.setDisable(!s4); if (s4) { rbS4Medium.setOpacity(1); rbS4Medium.setMouseTransparent(false); } }
        if (rbS4Hard   != null) { rbS4Hard.setDisable(!s4);   if (s4) { rbS4Hard.setOpacity(1);   rbS4Hard.setMouseTransparent(false); } }

        boolean s5 = unlocked >= 5;
        if (rbS5Easy   != null) { rbS5Easy.setDisable(!s5);   if (s5) { rbS5Easy.setOpacity(1);   rbS5Easy.setMouseTransparent(false); } }
        if (rbS5Medium != null) { rbS5Medium.setDisable(!s5); if (s5) { rbS5Medium.setOpacity(1); rbS5Medium.setMouseTransparent(false); } }
        if (rbS5Hard   != null) { rbS5Hard.setDisable(! s5);   if (s5) { rbS5Hard.setOpacity(1);   rbS5Hard.setMouseTransparent(false); } }

        boolean s6 = unlocked >= 6;
        if (rbS6Easy   != null) { rbS6Easy.setDisable(!s6);   if (s6) { rbS6Easy.setOpacity(1);   rbS6Easy.setMouseTransparent(false); } }
        if (rbS6Medium != null) { rbS6Medium.setDisable(!s6); if (s6) { rbS6Medium.setOpacity(1); rbS6Medium.setMouseTransparent(false); } }
        if (rbS6Hard   != null) { rbS6Hard.setDisable(!s6);   if (s6) { rbS6Hard.setOpacity(1);   rbS6Hard.setMouseTransparent(false); } }

        // si l'étape en attente est verrouillée, on la remplace par la première étape déverrouillée   

        RadioButton btn = null;
        for (var entry : rbToStep.entrySet()) {
            if (entry.getValue() == pendingStep) { 
                btn = entry.getKey(); 
                break; 
            }
        }
        if (btn != null && btn.isDisable()) {
            pendingStep = s6 ? Step.STEP6_EASY : s5 ? Step.STEP5_EASY : s4 ? Step.STEP4_EASY : s3 ? Step.STEP3_EASY : s2 ? Step.STEP2_EASY : Step.STEP1_EASY;
            selectRadioFor(pendingStep);
            updateSelectedLabel(pendingStep);
        }
    }

    /**
     * Charge les phrases de collisions depuis un fichier CSV.
     */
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

    /**
     * Définit le joueur actuel et met à jour les informations liées à sa
     * progression.
     * 
     * @param player le joueur à définir
     */
    public void setPlayer(Player player) {
        this.player = player;

        if (this.player.getHistorique() == null) {
            this.player.setHistorique(new java.util.HashMap<Step, Boolean>());
        }

        // Mettre à jour le score en provenance de l'historique
        this.player.updateScoreFromHistorique();

        if (playerScoreLabel != null) {
            playerScoreLabel.setText("Score: " + this.player.getScore());
        }

        int hist = highestCompletedStepFromHistorique();
        int nextStepNumber = Math.min(hist + 1, 6);
        Step nextStep = switch (nextStepNumber) {
            case 1 -> Step.STEP1_EASY;
            case 2 -> Step.STEP2_EASY;
            case 3 -> Step.STEP3_EASY;
            case 4 -> Step.STEP4_EASY;
            case 5 -> Step.STEP5_EASY;
            case 6 -> Step.STEP6_EASY;
            default -> Step.STEP1_EASY;
        };
        this.currentStep = nextStep;
        this.pendingStep = this.currentStep;

        this.model = new Maze(this.currentStep.getPercentWall(),
                this.currentStep.getWidth() / 2,
                this.currentStep.getHeight() / 2,
                this.player,
                this.type);
        this.vue = new MazeViewFX(model);
        this.gameArea.getChildren().setAll(vue);

        if (txtNomEtape != null) {
            this.txtNomEtape.setText("Étape actuelle : " + this.currentStep.getToString());
        }

        selectRadioFor(pendingStep);
        updateSelectedLabel(pendingStep);
        applyLocks();
        // applyStep gère désormais toutes les vues (fenêtre pour 3/5, carte pour 6)
        applyStep(currentStep, false);

        if (statusLabel != null && (defaultStatusText == null || defaultStatusText.isEmpty())) {
            defaultStatusText = statusLabel.getText();
        }
    }




    /**
     * Retourne à l'écran d'accueil.
     * 
     * @param event l'événement déclenché par l'utilisateur
     * @throws Exception si une erreur survient lors du chargement de la vue
     */
    @FXML
    public void goHome(ActionEvent event) throws Exception {
        if(timer != null) {
            timer.stop();
            if(audioPlayer != null) {
                audioPlayer.stop();
            }
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        StartView startView = new StartView();
        startView.show(stage);
    }

    /**
     * Initialise le contrôleur et configure les étapes disponibles.
     * <p>
     * Cette méthode est appelée automatiquement après le chargement de la vue.
     * </p>
     */
    @FXML
    public void initialize() {

        chargerPhrases();
        rbToStep.put(rbS1Easy, Step.STEP1_EASY);
        rbToStep.put(rbS1Medium, Step.STEP1_MEDIUM);
        rbToStep.put(rbS1Hard, Step.STEP1_HARD);

        rbToStep.put(rbS2Easy, Step.STEP2_EASY);
        rbToStep.put(rbS2Medium, Step.STEP2_MEDIUM);
        rbToStep.put(rbS2Hard, Step.STEP2_HARD);

        rbToStep.put(rbS3Easy,   Step.STEP3_EASY);
        rbToStep.put(rbS3Medium, Step.STEP3_MEDIUM);
        rbToStep.put(rbS3Hard,   Step.STEP3_HARD);
        
        rbToStep.put(rbS4Easy, Step.STEP4_EASY);
        rbToStep.put(rbS4Medium, Step.STEP4_MEDIUM);
        rbToStep.put(rbS4Hard, Step.STEP4_HARD);

        rbToStep.put(rbS5Easy, Step.STEP5_EASY);
        rbToStep.put(rbS5Medium, Step.STEP5_MEDIUM);
        rbToStep.put(rbS5Hard, Step.STEP5_HARD);

        rbToStep.put(rbS6Easy,   Step.STEP6_EASY);
        rbToStep.put(rbS6Medium, Step.STEP6_MEDIUM);
        rbToStep.put(rbS6Hard,   Step.STEP6_HARD);


        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
        gameArea.setOnMouseClicked(e -> gameArea.requestFocus());
        gameArea.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.UP || e.getCode() == KeyCode.Z) {
                tryMove(0, -1, isVueWindow);
                e.consume();
                return;
            }
            if (e.getCode() == KeyCode.DOWN || e.getCode() == KeyCode.S) {
                tryMove(0, 1, isVueWindow);
                e.consume();
                return;
            }
            if (e.getCode() == KeyCode.LEFT || e.getCode() == KeyCode.Q) {
                tryMove(-1, 0, isVueWindow);
                e.consume();
                return;
            }
            if (e.getCode() == KeyCode.RIGHT || e.getCode() == KeyCode.D) {
                tryMove(1, 0, isVueWindow);
                e.consume();
            }
        });

        if (btnChangeDiff != null)
            btnChangeDiff.setFocusTraversable(false);
        if (rbS1Easy != null)
            rbS1Easy.setFocusTraversable(false);
        if (rbS1Medium != null)
            rbS1Medium.setFocusTraversable(false);
        if (rbS1Hard != null)
            rbS1Hard.setFocusTraversable(false);
        if (rbS2Easy != null)
            rbS2Easy.setFocusTraversable(false);
        if (rbS2Medium != null)
            rbS2Medium.setFocusTraversable(false);
        if (rbS2Hard != null)
            rbS2Hard.setFocusTraversable(false);
        applyLocks();
        ajoutCss();

        // Affichage par défaut du score (avant setPlayer)
        if (this.playerScoreLabel != null) {
            this.playerScoreLabel.setText("Score: 0");
        }

        if (playerScoreLabel != null) {
            playerScoreLabel.setStyle(cssLabel);
            try { playerScoreLabel.setFont(FontController.getTexteFont(14)); } catch (Exception ignored) {}
        }
    }

    /**
     * Active la vue fenêtrée pour l'étape correspondante.
     */
    private void enableWindowView() {
        if (gameArea == null || model == null) return;
        if (windowVue == null) {
            windowVue = new StackPane();
        }
        windowVue.setVisible(true);
        windowVue.setManaged(true);

        this.vue = new MazeViewFX(model, true);
        this.gameArea.getChildren().setAll(vue);

        this.vueWindow = new MazeViewWindowFX(model, windowVue);
        this.vueWindow.update();

        this.isVueWindow = true;
        gameArea.requestFocus();
    }

    /**
     * Désactive la vue fenêtrée.
     */
    private void disableWindowView() {
        if (gameArea == null || model == null) return;
        if (windowVue != null) {
            windowVue.setVisible(false);
            windowVue.setManaged(false);
        }

        this.vue = new MazeViewFX(model);
        this.gameArea.getChildren().setAll(vue);

        this.vueWindow = null;
        this.isVueWindow = false;
        gameArea.requestFocus();
    }

    /**
     * Vérifie si une position correspond à un mur.
     *
     * @param x coordonnée x
     * @param y coordonnée y
     * @return true si c'est un mur
     */
    private boolean isWall(int x, int y) {
        if (y < 0 || y >= model.getHeight() || x < 0 || x >= model.getWidth())
            return true;
        return Cellule.WALL_TYPE.equals(model.getGrid()[y][x].getType());
    }

    /**
     * Vérifie si le joueur a atteint l'objectif du labyrinthe.
     * <p>
     * Si l'objectif est atteint, met à jour l'état de progression du joueur
     * </p>
     */
    private void checkWin() {
        int x = model.getPlayer().getX();
        int y = model.getPlayer().getY();

        if (Cellule.END_TYPE.equals(model.getGrid()[y][x].getType())) {

            movementBlocked = true;
            timer.stop();

            String msgWin;
            
            boolean isStep4 = (currentStep != null && currentStep.getStep() == 4);
            if (isStep4) {
                msgWin = "Limite de temps : 10 secondes, Temps effectué :  ";
            } else {
                msgWin = "GAGNÉ ! Labyrinthe complété en";
            }

            int minutes = temps / 60;
            if (minutes >= 2) {
                msgWin = msgWin  + " " + minutes + " minutes";
            } else if (minutes >= 1) {
                msgWin = msgWin  + " " + minutes + " minute"; // 1 minute
            }
            
            int secondes = temps % 60;
            if (secondes > 1) {
                msgWin = msgWin + " " + secondes + " secondes";
            } else if (secondes == 1) {
                msgWin = msgWin + " " + secondes + " seconde";
            }

            if (temps == 0) {
                msgWin = "Bah, 0 secondes? Comment t'as fais";
            }

            if (statusLabel != null) {
                statusLabel.setText(msgWin);
            }
            
            // Vérif si Step4 non valide
            if(isStep4 && temps>10) {
                audioPlayer.play("loseSound.mp3");
                return;
            }
            audioPlayer.play("winSound.mp3");

            if (player != null && player.getHistorique() != null) {
                player.getHistorique().put(currentStep, true);
                PlayerLogin.getInstance().updatePlayer(player);
            }

            updateSelectedLabel(currentStep);
            applyLocks();
            // mettre à jour affichage du score après complétion
            if (playerScoreLabel != null && player != null) {
                player.updateScoreFromHistorique();
                playerScoreLabel.setText("Score: " + player.getScore());
            }
        }
    }

    /** Affiche une phrase aléatoire de collision */
    private void afficherPhraseAleatoire() {
        if (!phrases.isEmpty()) {
            String phraseAleatoire = phrases.get(random.nextInt(phrases.size()));
            statusLabel.setText(phraseAleatoire);
        }
    }

    /** Change le message affiché lors d'une collision. */
    public void changerMessage() {
        afficherPhraseAleatoire();
    }

    /**
     * Tente de déplacer le joueur dans une direction donnée.
     * <p>
     * Si le déplacement est possible, met à jour la position du joueur et vérifie
     * si l'objectif est atteint.
     * </p>
     * 
     * @param dx déplacement en x
     * @param dy déplacement en y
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

            audioPlayer.play("bruitCoup.mp3");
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
            audioPlayer.play("pickup.mp3");
            statusLabel.setText(" Item collecté : " + item.getType().getName() + " " + item.getType().getSymbol());
        }

        hitCount = 0;
        checkWin();
    }

    /** Génère un nouveau labyrinthe pour l'étape actuelle. */
    public void genererNewMaze() {
        try {
            int percentWall = this.currentStep.getPercentWall();
            int width = this.currentStep.getWidth();
            int heigth = this.currentStep.getHeight();

            this.model = new Maze(percentWall, width / 2, heigth / 2, this.player, this.type);
            this.vue = new MazeViewFX(model);
            this.gameArea.getChildren().setAll(vue);
            if (currentStep.getStep() == 6) {
                // Étape 6 : forcer la vue carte à chaque régénération
                this.gameArea.getChildren().setAll(new MazeViewMapFX(this.model));
                if (windowVue != null) {
                    windowVue.setVisible(false);
                    windowVue.setManaged(false);
                }
                this.vueWindow = null;
                this.isVueWindow = false;
            } else if (currentStep.getStep() == 3 || currentStep.getStep() == 5) {
                enableWindowView();
            } else {
                disableWindowView();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        movementBlocked = false;
        startTimer();
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
    }

    /**
     * Gère la sélection d'une difficulté via un RadioButton.
     *
     * @param e l'événement déclenché
     */
    @FXML
    private void onDifficultySelected(ActionEvent e) {
        if (!(e.getSource() instanceof RadioButton rb))
            return;
        Step chosen = rbToStep.get(rb);
        if (chosen == null)
            return;
        pendingStep = chosen;
        updateSelectedLabel(pendingStep);
    }

    /**
     * Change le niveau sélectionné par le joueur.
     * 
     * @param e l'événement déclenché par l'utilisateur
     */
    @FXML
    public void changeNiveau(ActionEvent e) {
        currentStep = pendingStep;
        applyStep(currentStep, true);
        selectRadioFor(currentStep);
        updateSelectedLabel(currentStep);
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
    }

    /**
     * Sélectionne le RadioButton correspondant à une étape donnée.
     *
     * @param step étape à sélectionner
     */
    private void selectRadioFor(Step step) {
        for (Map.Entry<RadioButton, Step> e : rbToStep.entrySet()) {
            e.getKey().setSelected(e.getValue() == step);
        }
    }

    /**
     * Met à jour l'étiquette affichant le niveau sélectionné.
     * 
     * @param step l'étape sélectionnée
     */
    private void updateSelectedLabel(Step step) {
        if (selectedLevelLabel == null || step == null)
            return;

        String diffText = switch (step) {
            case STEP1_EASY, STEP2_EASY, STEP3_EASY, STEP4_EASY, STEP5_EASY, STEP6_EASY -> "EASY";
            case STEP1_MEDIUM, STEP2_MEDIUM, STEP3_MEDIUM, STEP4_MEDIUM, STEP5_MEDIUM, STEP6_MEDIUM  -> "MEDIUM";
            case STEP1_HARD, STEP2_HARD, STEP3_HARD, STEP4_HARD, STEP5_HARD, STEP6_HARD -> "HARD";
        };
        int stepNum = step.getStep();

        // niveau complété pour ce joueur?
        boolean completed = false;
        if (player != null && player.getHistorique() != null) {
            Boolean ok = player.getHistorique().get(step);
            completed = (ok != null && ok);
        }

        selectedLevelLabel.setText(
                "Niveau sélectionné : Step " + stepNum + " – " + diffText +
                        " (" + (completed ? "complété" : "non complété") + ")");
    }

    /**
     * Retourne l'étape la plus élevée complétée à partir de l'historique du joueur.
     *
     * @return numéro de l'étape la plus élevée complétée
     */
    private int highestCompletedStepFromHistorique() {
        if (player == null || player.getHistorique() == null) return 0;
        int max = 0;
        for (var e : player.getHistorique().entrySet()) {
            Object key = e.getKey();
            Boolean done = e.getValue();
            if (!Boolean.TRUE.equals(done)) continue; // Change d'iterration dans la boucle si donne n'est pas true
            // Ce code n'est exécuté QUE si done == true
            int stepNum = 0;
            if (key instanceof Step s) {
                stepNum = s.getStep(); // 1,2,3
            } else {
                String k = String.valueOf(key).toUpperCase();
                if (k.contains("STEP1")) stepNum = 1;
                else if (k.contains("STEP2")) stepNum = 2;
                else if (k.contains("STEP3")) stepNum = 3;
                else if (k.contains("STEP4")) stepNum = 4;
                else if (k.contains("STEP5")) stepNum = 5;
                else if (k.contains("STEP6")) stepNum = 6;
            }
            if (stepNum > max) max = stepNum;
        }
        return max;
    }

    /**
     * Applique une étape spécifique et met à jour le labyrinthe.
     *
     * @param step étape à appliquer
     * @param withFeedback indique si un message de feedback doit être affiché
     */
    private void applyStep(Step step, boolean withFeedback) {
        if (step == null)
            return;

        this.currentStep = step;

        int w = step.getWidth();
        int h = step.getHeight();
        double percent = step.getPercentWall();
        this.model = new Maze((int) percent, w / 2, h / 2,this.player, this.type);

        this.vue = new MazeViewFX(this.model);
        this.gameArea.getChildren().setAll(this.vue);
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
        if (withFeedback && statusLabel != null) {
            statusLabel.setText("Niveau appliqué : " + w + "x" + h + " (" + percent + "% murs)");
        }
        if (txtNomEtape != null) {
            txtNomEtape.setText("Étape actuelle : " + step.getToString());
        }
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
        if (step.getStep() == 6) {
            // Étape 6 : vue carte directe
            this.gameArea.getChildren().setAll(new MazeViewMapFX(this.model));
            if (windowVue != null) {
                windowVue.setVisible(false);
                windowVue.setManaged(false);
            }
            this.vueWindow = null;
            this.isVueWindow = false;
        } else if (step.getStep() == 3 || step.getStep() == 5) {
            enableWindowView();
        } else {
            disableWindowView();
        }
        movementBlocked = false;
        startTimer();

    }

    /** Applique le style CSS aux composants de l'interface. */
    public void ajoutCss() {
        String cssButton =  "-fx-background-color: #404F39;" +
                                "-fx-border-color: #000000;" +
                                "-fx-border-radius: 10px;" +
                                "-fx-border-width: 2px;" + 
                                "-fx-text-fill: #FFFFFF;";

        String cssLabel = "-fx-text-fill: #ffffff";

        if (this.gameArea != null) {
            this.gameArea.setStyle(
                    "-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/patternSheika.png');"
                            + "-fx-background-position: center;"
                            + "-fx-background-size: cover;"
                            + "-fx-border-radius : 10px;");
        }

        if (this.conrolPane != null) {
            this.conrolPane.setStyle("-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/patternMurPierre.png');"
                    + "-fx-background-position: center;"
                    + "-fx-background-size: cover;"
                    + "-fx-border-radius : 10px;");
        }

        if (this.windowVue != null) {
            this.windowVue.setStyle("-fx-background-image: url('/fr/univlille/iut/sae/labyrinthe/asset/parchemin.png');"
                    + "-fx-background-position: center;"
                    + "-fx-background-size: cover;");
        }

        if (this.statusLabel != null) {
            this.statusLabel.setStyle(cssLabel);
            try { this.statusLabel.setFont(FontController.getTexteFont()); } catch (Exception ignored) {}
        }

        if (this.fixTimerLabel != null) {
            this.fixTimerLabel.setStyle(cssLabel);
            try { this.fixTimerLabel.setFont(FontController.getTexteFont()); } catch (Exception ignored) {}
        }

        if (this.timerLabel != null) {
            this.timerLabel.setStyle(cssLabel);
            try { this.timerLabel.setFont(FontController.getTexteFont()); } catch (Exception ignored) {}
        }

        if (this.easy != null) { this.easy.setStyle(cssLabel); try { easy.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }
        if (this.medium != null) { this.medium.setStyle(cssLabel); try { medium.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }
        if (this.hard != null) { this.hard.setStyle(cssLabel); try { hard.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }

        if (this.stepUn != null) { this.stepUn.setStyle(cssLabel); try { stepUn.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }
        if (this.stepDeux != null) { this.stepDeux.setStyle(cssLabel); try { stepDeux.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }
        if (this.stepTrois != null) { this.stepTrois.setStyle(cssLabel); try { stepTrois.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }
        if (this.stepQuatre != null) { this.stepQuatre.setStyle(cssLabel); try { stepQuatre.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }
        if (this.stepCinq != null) { this.stepCinq.setStyle(cssLabel); try { stepCinq.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }
        if (this.stepSix != null) { this.stepSix.setStyle(cssLabel); try { stepSix.setFont(FontController.getTexteFont(12)); } catch (Exception ignored) {} }

        if (this.selectedLevelLabel != null) { this.selectedLevelLabel.setStyle(cssLabel); try { selectedLevelLabel.setFont(FontController.getTexteFont()); } catch (Exception ignored) {} }

        if (this.btnChangeNiv != null) { this.btnChangeNiv.setStyle(cssButton); try { btnChangeNiv.setFont(FontController.getTexteFont()); } catch (Exception ignored) {} }
        if (this.btnGoHome != null) { this.btnGoHome.setStyle(cssButton); try { btnGoHome.setFont(FontController.getTexteFont()); } catch (Exception ignored) {} }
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

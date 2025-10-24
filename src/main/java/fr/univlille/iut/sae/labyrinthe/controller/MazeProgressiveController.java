package fr.univlille.iut.sae.labyrinthe.controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import fr.univlille.iut.sae.labyrinthe.model.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.Step;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewFX;
import fr.univlille.iut.sae.labyrinthe.view.MazeViewWindowFX;
import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MazeProgressiveController {

    @FXML
    private RadioButton rbS1Easy, rbS1Medium, rbS1Hard;
    @FXML
    private RadioButton rbS2Easy, rbS2Medium, rbS2Hard;

    @FXML
    private Button btnChangeDiff;
    @FXML
    private VBox conrolPane;
    @FXML
    private Button btnChangeNiv;
    @FXML
    private Button btnGoHome;
    @FXML
    private Label easy;
    @FXML
    private Label medium;
    @FXML
    private Label hard;
    @FXML
    private Label stepUn;
    @FXML
    private Label stepDeux;

    private int hitCount = 0;

    private MazeViewWindowFX vueWindow;

    @FXML
    private StackPane gameArea;

    private String defaultStatusText;

    @FXML
    private Label txtNomEtape, statusLabel;

    private List<String> phrases = new ArrayList<>();
    private Random random = new Random();

    private Player player;
    private Maze model;
    private MazeViewFX vue;

    private GenerationType type = GenerationType.PATH_MERGING;

    @FXML
    private ToggleGroup allStepsGroup;
    @FXML
    private Label selectedLevelLabel;

    private java.util.List<String> phrasesColision = new java.util.ArrayList<>();
    private final java.util.Random rng = new java.util.Random();

    private Step currentStep = Step.STEP1_EASY;
    private Step pendingStep = currentStep;
    private final Map<RadioButton, Step> rbToStep = new HashMap<>();

    private boolean isStep2Unlocked() {
        if (player == null || player.getHistorique() == null)
            return false;
        // Débloqué si au moins un niveau du Step 1 est marqué vrai
        for (java.util.Map.Entry<fr.univlille.iut.sae.labyrinthe.model.Step, Boolean> e : player.getHistorique()
                .entrySet()) {
            fr.univlille.iut.sae.labyrinthe.model.Step s = e.getKey();
            if (s.getStep() == 1 && Boolean.TRUE.equals(e.getValue())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Met à jour l'état des boutons radio en fonction de la progression du joueur.
     */
    private void updateLockState() {
        boolean unlocked = isStep2Unlocked();
        if (rbS2Easy != null)
            rbS2Easy.setDisable(!unlocked);
        if (rbS2Medium != null)
            rbS2Medium.setDisable(!unlocked);
        if (rbS2Hard != null)
            rbS2Hard.setDisable(!unlocked);
    }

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

        this.currentStep = this.player.getMaxEtape();
        this.model = new Maze(this.currentStep.getPercentWall(), this.currentStep.getWidth() / 2,
                this.currentStep.getHeight() / 2, this.type);
        this.vue = new MazeViewFX(model);
        // Ajout de la vue dans le StackPane
        this.gameArea.getChildren().add(vue);
        this.txtNomEtape.setText("Etape actuel : " + this.currentStep.getToString());
        updateLockState();

        selectRadioFor(currentStep);
        pendingStep = currentStep;
        updateSelectedLabel(pendingStep);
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
        updateLockState();

        chargerPhrases();
        rbToStep.put(rbS1Easy, Step.STEP1_EASY);
        rbToStep.put(rbS1Medium, Step.STEP1_MEDIUM);
        rbToStep.put(rbS1Hard, Step.STEP1_HARD);

        rbToStep.put(rbS2Easy, Step.STEP2_EASY);
        rbToStep.put(rbS2Medium, Step.STEP2_MEDIUM);
        rbToStep.put(rbS2Hard, Step.STEP2_HARD);

        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
        gameArea.setOnMouseClicked(e -> gameArea.requestFocus());

        // 7️⃣ Gestion du clavier (même code que le mode libre)
        gameArea.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.UP || e.getCode() == KeyCode.Z) {
                tryMove(0, -1, false);
                e.consume();
                return;
            }
            if (e.getCode() == KeyCode.DOWN || e.getCode() == KeyCode.S) {
                tryMove(0, 1, false);
                e.consume();
                return;
            }
            if (e.getCode() == KeyCode.LEFT || e.getCode() == KeyCode.Q) {
                tryMove(-1, 0, false);
                e.consume();
                return;
            }
            if (e.getCode() == KeyCode.RIGHT || e.getCode() == KeyCode.D) {
                tryMove(1, 0, false);
                e.consume();
            }

        });

        // 8️⃣ (Optionnel) désactive le focus sur les boutons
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

        ajoutCss();
    }

    private boolean isWall(int x, int y) {
        if (y < 0 || y >= model.getHeight() || x < 0 || x >= model.getWidth())
            return true;
        return Cellule.WALL_TYPE.equals(model.getGrid()[y][x].getType());
    }

    /**
     * Vérifie si le joueur a atteint l'objectif du labyrinthe.
     * <p>
     * Si l'objectif est atteint, met à jour l'état de progression du joueur et
     * génère un nouveau labyrinthe.
     * </p>
     */
    private void checkWin() {
        int x = model.getPlayer().getX();
        int y = model.getPlayer().getY();
        if (Cellule.END_TYPE.equals(model.getGrid()[y][x].getType())) {
            boolean wasUnlocked = isStep2Unlocked();

            if (statusLabel != null)
                statusLabel.setText("GAGNÉ !");

            PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
            delay.setOnFinished(e -> {
                if (statusLabel != null)
                    statusLabel.setText("");
                if (player != null && player.getHistorique() != null) {
                    player.getHistorique().put(currentStep, true);
                }
                updateSelectedLabel(currentStep);
                updateLockState();

                boolean nowUnlocked = isStep2Unlocked();
                if (!wasUnlocked && nowUnlocked && statusLabel != null) {
                    statusLabel.setText("bravo! Step 2 débloqué");
                }

                genererNewMaze();
                gameArea.setFocusTraversable(true);
                gameArea.requestFocus();
            });
            delay.play();
        }
    }

    private void afficherPhraseAleatoire() {
        if (!phrases.isEmpty()) {
            String phraseAleatoire = phrases.get(random.nextInt(phrases.size()));
            statusLabel.setText(phraseAleatoire);
        }
    }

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
        int cx = model.getPlayer().getX();
        int cy = model.getPlayer().getY();
        int nx = cx + dx;
        int ny = cy + dy;

        if (!isWall(nx, ny)) {
            model.getPlayer().seDeplacer(nx, ny);
            if (statusLabel != null)
                statusLabel.setText("");
            hitCount = 0;
            if (!isWindow) {
                vue.dessiner();
            } else if (isWindow && vueWindow != null) {
                vueWindow.update();
            }

            checkWin();
        } else {
            if (hitCount == 20) {
                if (statusLabel != null)
                    statusLabel.setText("Non mais la t'abuse frérot c'est un mur tu vas pas passer");
                ++hitCount;
            } else {
                ++hitCount;
                changerMessage();
            }

        }

    }

    /**
     * Génère un nouveau labyrinthe pour l'étape actuelle.
     */
    public void genererNewMaze() {
        try {
            int percentWall = this.currentStep.getPercentWall();
            int width = this.currentStep.getWidth();
            int heigth = this.currentStep.getHeight();

            this.model = new Maze(percentWall, width / 2, heigth / 2, this.type);
            this.vue = new MazeViewFX(model);
            this.gameArea.getChildren().setAll(vue);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        gameArea.setFocusTraversable(true);
        gameArea.requestFocus();
    }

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
     * @param event l'événement déclenché par l'utilisateur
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
            case STEP1_EASY, STEP2_EASY -> "EASY";
            case STEP1_MEDIUM, STEP2_MEDIUM -> "MEDIUM";
            case STEP1_HARD, STEP2_HARD -> "HARD";
        };
        int stepNum = (step.getStep() == 1) ? 1 : 2;

        // Est-ce que ce niveau est complété pour CE joueur ?
        boolean completed = false;
        if (player != null && player.getHistorique() != null) {
            Boolean ok = player.getHistorique().get(step);
            completed = (ok != null && ok);
        }

        selectedLevelLabel.setText(
                "Niveau sélectionné : Step " + stepNum + " – " + diffText +
                        " (" + (completed ? "complété" : "non complété") + ")");
    }

    private void applyStep(Step step, boolean withFeedback) {
        if (step == null)
            return;

        this.currentStep = step;

        int w = step.getWidth();
        int h = step.getHeight();
        double percent = step.getPercentWall();
        this.model = new Maze((int) percent, w / 2, h / 2, this.type);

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
    }

    private void selectRadio(int step, String diff) {
        RadioButton target = switch (step + "-" + diff) {
            case "1-Easy" -> rbS1Easy;
            case "1-Medium" -> rbS1Medium;
            case "1-Hard" -> rbS1Hard;
            case "2-Easy" -> rbS2Easy;
            case "2-Medium" -> rbS2Medium;
            case "2-Hard" -> rbS2Hard;
            default -> null;
        };
        if (target != null)
            target.setSelected(true);
    }

    private int[] parseStepDiffFromId(String fxId) {
        if (fxId == null)
            return null;
        // attend rbS{1..3}{Easy|Medium|Hard}
        if (!fxId.startsWith("rbS"))
            return null;
        int step = Character.getNumericValue(fxId.charAt(3));
        int idx = fxId.endsWith("Easy") ? 1 : fxId.endsWith("Medium") ? 2 : fxId.endsWith("Hard") ? 3 : 0;
        if (step < 1 || step > 3 || idx == 0)
            return null;
        return new int[] { step, idx };
    }

    public void ajoutCss() {
        String cssButton = "-fx-font-size: 14px;" +
                "-fx-background-color: #404F39;" +
                "-fx-border-color: #68603B;" +
                "-fx-text-fill: #ffffff;" +
                "-fx-border-width: 2px;";
        String cssLabel = "-fx-text-fill: #ffffff";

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
        this.statusLabel.setStyle(cssLabel);
        this.easy.setStyle(cssLabel);
        this.medium.setStyle(cssLabel);
        this.hard.setStyle(cssLabel);
        this.stepUn.setStyle(cssLabel);
        this.stepDeux.setStyle(cssLabel);
        this.selectedLevelLabel.setStyle(cssLabel);

        this.btnChangeNiv.setStyle(cssButton);
        this.btnGoHome.setStyle(cssButton);

    }

}

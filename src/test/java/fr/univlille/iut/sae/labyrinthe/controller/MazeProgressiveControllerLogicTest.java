package fr.univlille.iut.sae.labyrinthe.controller;


import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.Step;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import fr.univlille.iut.sae.labyrinthe.TestFXInit;
import org.junit.jupiter.api.Assumptions;


/**
 * Tests de logique de MazeProgressiveController sans passer par FXML.
 */


public class MazeProgressiveControllerLogicTest {
    private MazeProgressiveController controller;

    @BeforeAll
    static void initFX() {
        boolean isCI = "true".equalsIgnoreCase(System.getenv("CI"));
        Assumptions.assumeFalse(isCI, "Tests JavaFX désactivés en CI (pas d'affichage dispo)");

        TestFXInit.init();
    }


    @BeforeEach
    void setUp() throws Exception{
       controller = new MazeProgressiveController();
       setPrivateField("gameArea", new StackPane());
       setPrivateField("statusLabel", new Label());
       setPrivateField("selectedLevelLabel", new Label());
       setPrivateField("timerLabel", new Label());

       Player p = new Player("TestPlayer");
       p.setHistorique(new HashMap<>());
       setPrivateField("player", p);

        setPrivateField("currentStep", Step.STEP3_EASY);
        setPrivateField("pendingStep", Step.STEP3_EASY);

        Maze m = new Maze(Step.STEP3_EASY.getPercentWall(),
                Step.STEP3_EASY.getWidth() / 2,
                Step.STEP3_EASY.getHeight() / 2,
                p,
                fr.univlille.iut.sae.labyrinthe.model.GenerationType.PATH_MERGING);
        setPrivateField("model", m);
    }

    private void setPrivateField(String name, Object value) throws Exception {
        Field f = MazeProgressiveController.class.getDeclaredField(name);
        f.setAccessible(true);
        f.set(controller, value);
    }

    private Object getPrivateField(String name) throws Exception {
        Field f = MazeProgressiveController.class.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(controller);
    }

    private void invokePrivate(String name, Class<?>[] types, Object... args) throws Exception {
        Method m = MazeProgressiveController.class.getDeclaredMethod(name, types);
        m.setAccessible(true);
        m.invoke(controller, args);
    }

    @Test
    void test_genererNewMaze_debloque_mouvement() throws Exception {
        setPrivateField("movementBlocked", true);
        controller.genererNewMaze();
        assertFalse((boolean) getPrivateField("movementBlocked"),
                "movementBlocked devrait être remis à false après génération");
    }

    @Test
    void test_applyStep_step6_force_vue_carte_et_debloque() throws Exception {
        invokePrivate("applyStep", new Class[]{Step.class, boolean.class}, Step.STEP6_EASY, false);
        assertFalse((boolean) getPrivateField("isVueWindow"),
                "Vue fenêtrée ne doit pas être active en step 6");
        assertFalse((boolean) getPrivateField("movementBlocked"),
                "Blocage mouvement doit être désactivé après applyStep");
    }

    @Test
    void test_applyStep_step3_active_vue_fenetree() throws Exception {
        invokePrivate("applyStep", new Class[]{Step.class, boolean.class}, Step.STEP3_MEDIUM, false);
        assertTrue((boolean) getPrivateField("isVueWindow"),
                "Step 3 doit activer la vue fenêtrée");
    }

    @Test
    void test_updateSelectedLabel_affiche_etat_completion() throws Exception {
        Player p = (Player) getPrivateField("player");
        Map<Step, Boolean> hist = p.getHistorique();
        hist.put(Step.STEP3_EASY, true);
        setPrivateField("player", p);

        invokePrivate("updateSelectedLabel", new Class[]{Step.class}, Step.STEP3_EASY);
        Label lbl = (Label) getPrivateField("selectedLevelLabel");
        assertTrue(lbl.getText().contains("complété"),
                "Le label doit indiquer l'étape comme complétée");
    }

    @Test
    void test_highestCompletedStepFromHistorique() throws Exception {
        Player p = (Player) getPrivateField("player");
        p.getHistorique().put(Step.STEP1_EASY, true);
        p.getHistorique().put(Step.STEP2_HARD, true);
        p.getHistorique().put(Step.STEP4_MEDIUM, true);
        setPrivateField("player", p);

        Method m = MazeProgressiveController.class.getDeclaredMethod("highestCompletedStepFromHistorique");
        m.setAccessible(true);
        int max = (int) m.invoke(controller);
        assertEquals(4, max);
    }

    @Test
    void test_changement_niveau_applyStep_reset_blockage() throws Exception {
        setPrivateField("movementBlocked", true);
        setPrivateField("pendingStep", Step.STEP5_EASY);
        controller.changeNiveau(null);
        assertFalse((boolean) getPrivateField("movementBlocked"),
                "Le changement de niveau doit réinitialiser le blocage");
    }
}


package fr.univlille.iut.sae.labyrinthe.controller;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.Step;
import javafx.application.Platform;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import fr.univlille.iut.sae.labyrinthe.TestFXInit;
import org.junit.jupiter.api.Assumptions;

/**
 * Vérifie le déverrouillage progressif des étapes
 */
public class MazeProgressiveControllerLockTest{

    @BeforeAll
    static void initFX() {
        boolean isCI = "true".equalsIgnoreCase(System.getenv("CI"));
        Assumptions.assumeFalse(isCI, "Tests JavaFX désactivés en CI (pas d'affichage dispo)");

        TestFXInit.init();
    }

    @Test
    void test_applyLocks_debloque_suivantes() throws Exception {
        MazeProgressiveController c = new MazeProgressiveController();
        injectBase(c);

        Player p = new Player("p");
        p.setHistorique(new HashMap<>());
        p.getHistorique().put(Step.STEP1_EASY, true); // step 1 complété
        set(c, "player", p);

        Method applyLocks = MazeProgressiveController.class.getDeclaredMethod("applyLocks");
        applyLocks.setAccessible(true);
        applyLocks.invoke(c);

        RadioButton rbS2Easy = (RadioButton) get(c, "rbS2Easy");
        assertFalse(rbS2Easy.isDisable(), "Step 2 doit être débloquée après completion de Step 1");
    }

    private void injectBase(MazeProgressiveController c) throws Exception {
        set(c, "gameArea", new StackPane());
        set(c, "statusLabel", new Label());
        set(c, "selectedLevelLabel", new Label());
        set(c, "rbS1Easy", new RadioButton());
        set(c, "rbS1Medium", new RadioButton());
        set(c, "rbS1Hard", new RadioButton());
        set(c, "rbS2Easy", new RadioButton());
        set(c, "rbS2Medium", new RadioButton());
        set(c, "rbS2Hard", new RadioButton());
        Method init = MazeProgressiveController.class.getDeclaredMethod("initialize");
        init.setAccessible(true);
        init.invoke(c);
    }

    private static void set(Object o, String fName, Object v) throws Exception {
        Field f = o.getClass().getDeclaredField(fName);
        f.setAccessible(true);
        f.set(o, v);
    }

    private static Object get(Object o, String fName) throws Exception {
        Field f = o.getClass().getDeclaredField(fName);
        f.setAccessible(true);
        return f.get(o);
    }
}

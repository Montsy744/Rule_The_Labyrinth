package fr.univlille.iut.sae.labyrinthe.controller;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import fr.univlille.iut.sae.labyrinthe.model.*;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import fr.univlille.iut.sae.labyrinthe.TestFXInit;

/**
 * Test du flux de victoire: passage à END -> blocage -> régénération.
 */

public class MazeProgressiveControllerWinTest {

    @BeforeAll
    static void initFX() {
        TestFXInit.init();
    }

    @Test
    void test_checkWin_bloque_et_debloque_apres_generation() throws Exception {
        MazeProgressiveController c = new MazeProgressiveController();
        set(c, "gameArea", new StackPane());
        set(c, "statusLabel", new Label());
        Player p = new Player("p");
        p.setHistorique(new HashMap<>());
        set(c, "player", p);
        set(c, "currentStep", Step.STEP1_EASY);

        Maze maze = new Maze(Step.STEP1_EASY.getPercentWall(),
                Step.STEP1_EASY.getWidth() / 2,
                Step.STEP1_EASY.getHeight() / 2,
                p,
                GenerationType.PATH_MERGING);
        int py = maze.getPlayer().getY();
        int px = maze.getPlayer().getX();
        maze.getGrid()[py][px] = fr.univlille.iut.sae.labyrinthe.model.cellule.CelluleFactory.END;
        set(c, "model", maze);

        Method checkWin = MazeProgressiveController.class.getDeclaredMethod("checkWin");
        checkWin.setAccessible(true);
        checkWin.invoke(c);

        assertTrue((boolean) get(c, "movementBlocked"),
                "Le mouvement doit être bloqué juste après victoire");

        // Attendre la PauseTransition (1.5s)
        Thread.sleep(1800);

        assertFalse((boolean) get(c, "movementBlocked"),
                "Le mouvement doit être débloqué après génération du nouveau labyrinthe");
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

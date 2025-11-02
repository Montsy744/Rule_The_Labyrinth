package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ProgressTest {

    @Test
    public void test_progress_initialization() {
        Step step = Step.fromLevelAndDifficulty(2, 3);
        Progress progress = new Progress(step);
        assertEquals(step, progress.getStep());
    }

    @Test
    public void test_set_step() {
        Step step1 = Step.fromLevelAndDifficulty(1, 1);
        Step step2 = Step.fromLevelAndDifficulty(2, 2);
        Progress progress = new Progress(step1);

        progress.setStep(step2);
        assertEquals(step2, progress.getStep());
    }

    @Test
    public void test_changer_niveau() {
        Step step = Step.fromLevelAndDifficulty(1, 1);
        Progress progress = new Progress(step);

        progress.changerNiveau(3, 4);
        assertEquals(Step.fromLevelAndDifficulty(3, 4), progress.getStep());
    }

    @Test
    public void test_getters(){
        Step step = Step.fromLevelAndDifficulty(1, 2);
        Progress progress = new Progress(step);
        assertEquals(1, progress.getStepNum());
        assertEquals(2, progress.getStepDiff());
        progress.setStepNum(2);
        progress.setStepDiff(3);
        assertEquals(2, progress.getStepNum());
        assertEquals(3, progress.getStepDiff());

    }
}

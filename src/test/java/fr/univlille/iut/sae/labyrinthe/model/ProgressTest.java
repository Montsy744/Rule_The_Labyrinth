package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ProgressTest {

    @Test
    public void testProgressInitialization() {
        Step step = Step.fromLevelAndDifficulty(2, 3);
        Progress progress = new Progress(step);
        assertEquals(step, progress.getStep());
    }

    @Test
    public void testSetStep() {
        Step step1 = Step.fromLevelAndDifficulty(1, 1);
        Step step2 = Step.fromLevelAndDifficulty(2, 2);
        Progress progress = new Progress(step1);

        progress.setStep(step2);
        assertEquals(step2, progress.getStep());
    }

    @Test
    public void testChangerNiveau() {
        Step step = Step.fromLevelAndDifficulty(1, 1);
        Progress progress = new Progress(step);

        progress.changerNiveau(3, 4);
        assertEquals(Step.fromLevelAndDifficulty(3, 4), progress.getStep());
    }
}

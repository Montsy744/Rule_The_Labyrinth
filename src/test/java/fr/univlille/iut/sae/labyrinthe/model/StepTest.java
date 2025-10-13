package fr.univlille.iut.sae.labyrinthe.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StepTest {

    @Test
    void testFromLevelAndDifficulty() {
        assertEquals(Step.STEP1_EASY, Step.fromLevelAndDifficulty(1, 1));
        assertEquals(Step.STEP2_HARD, Step.fromLevelAndDifficulty(2, 3));
        // Test default fallback
        assertEquals(Step.STEP1_EASY, Step.fromLevelAndDifficulty(3, 5));
    }

    @Test
    void testGetters() {
        Step s = Step.STEP2_MEDIUM;
        assertEquals(2, s.getStep());
        assertEquals(2, s.getDiff());
        assertEquals(40, s.getPercentWall());
        assertEquals(40, s.getWidth());
        assertEquals(40, s.getHeight());
    }
}

package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class StepTest {

    @Test
    public void test_from_level_and_difficulty() {
        assertEquals(Step.STEP1_EASY, Step.fromLevelAndDifficulty(1, 1));
        assertEquals(Step.STEP2_HARD, Step.fromLevelAndDifficulty(2, 3));
    }

    @Test
    public void test_from_level_and_difficulty_invalid() {
        assertEquals(Step.STEP1_EASY, Step.fromLevelAndDifficulty(3, 5));
    }

    @Test
    void test_getters() {
        Step s = Step.STEP2_MEDIUM;
        assertEquals(2, s.getStep());
        assertEquals(2, s.getDiff());
        assertEquals(40, s.getPercentWall());
        assertEquals(40, s.getWidth());
        assertEquals(40, s.getHeight());
    }
}

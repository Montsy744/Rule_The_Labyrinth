package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class StepTest {

    @Test
    public void test_from_level_and_difficulty() {
        assertEquals(Step.STEP1_EASY, Step.fromLevelAndDifficulty(1, 1));
        assertEquals(Step.STEP2_HARD, Step.fromLevelAndDifficulty(2, 3));
        assertEquals(Step.STEP6_EASY, Step.fromLevelAndDifficulty(6, 1));
        assertEquals(Step.STEP6_MEDIUM, Step.fromLevelAndDifficulty(6, 2));
        assertEquals(Step.STEP6_HARD, Step.fromLevelAndDifficulty(6, 3));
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
        assertEquals(90, s.getPercentWall());
        assertEquals(35, s.getWidth());
        assertEquals(35, s.getHeight());
    }

    @Test
    void test_get_to_string() {
        Step s = Step.STEP1_HARD;
        assertEquals("étape 1, niveau difficile", s.getToString());
    }
}

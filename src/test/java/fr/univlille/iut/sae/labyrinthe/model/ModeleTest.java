package fr.univlille.iut.sae.labyrinthe.model;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ModeleTest {

    private Player pTest;
    private Step sTest;
    private Labyrinth lTest;
    private Labyrinth l2Test;
    private Position posTest;
    private Progress progTest;

    @BeforeEach
    public void setup() {
        pTest = new Player("PatrickTesteur");
        sTest = Step.STEP1_MEDIUM;
        lTest = new Labyrinth(20, 20, 20, pTest);
        l2Test = new Labyrinth(sTest, pTest);
        posTest = new Position(5, 5);
        progTest = new Progress(sTest);
    }

    @Test
    public void testPosition() {
        assertEquals(5, posTest.getX());
        assertEquals(5, posTest.getY());
        posTest.setX(8);
        posTest.setY(9);
        assertEquals(8, posTest.getX());
        assertEquals(9, posTest.getY());
    }

    @Test
    public void testPlayer() {
        assertEquals("PatrickTesteur", pTest.getUsername());
    }

    @Test
    public void testProgress() {
        assertEquals(Step.STEP1_MEDIUM, progTest.getStep());
        progTest.setStep(Step.STEP2_HARD);
        assertEquals(Step.STEP2_HARD, progTest.getStep());
    }

}

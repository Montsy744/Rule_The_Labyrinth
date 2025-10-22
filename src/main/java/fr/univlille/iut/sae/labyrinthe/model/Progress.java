package fr.univlille.iut.sae.labyrinthe.model;

import java.io.Serializable;

public class Progress implements Serializable{
    private static final long serialVersionUID = 1L;
    private Step step;
    private int stepNum;
    private int stepDiff;

    public Progress(Step step) {
        this.step = step;
        this.stepNum = this.step.getStep();
        this.stepDiff = this.step.getDiff();
    }

    public Step getStep() {
        return this.step;
    }
    public void setStep(Step step) {
        this.step = step;
    }

        
    public int getStepNum() {
        return this.stepNum;
    }
    public void setStepNum(int step) {
        this.stepNum = step;
    }

    public int getStepDiff() {
        return this.stepDiff;
    }
    public void setStepDiff(int step) {
        this.stepDiff = step;
    }

    public void changerNiveau(int niv, int diff) {
        this.setStep(Step.fromLevelAndDifficulty(niv, diff));
    }
}

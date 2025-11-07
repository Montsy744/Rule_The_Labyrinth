package fr.univlille.iut.sae.labyrinthe.model;

import java.io.Serializable;

/**
 * Représente la progression d'un joueur dans le mode progression du labyrinthe.
 * <p>
 * La progression est définie par l'étape courante (step), son numéro et sa difficulté.
 * </p>
 */
public class Progress implements Serializable{
    private static final long serialVersionUID = 1L;
    private Step step;
    private int stepNum;
    private int stepDiff;

    /**
     * Crée une progression initialisée avec une étape donnée.
     *
     * @param step étape initiale
     */
    public Progress(Step step) {
        this.step = step;
        this.stepNum = this.step.getStep();
        this.stepDiff = this.step.getDiff();
    }

    /**
     * Retourne l'étape actuelle.
     *
     * @return l'étape actuelle
     */
    public Step getStep() {
        return this.step;
    }

    /**
     * Définit l'étape actuelle.
     *
     * @param step nouvelle étape
     */
    public void setStep(Step step) {
        this.step = step;
    }

    /**
     * Retourne le numéro de l'étape actuelle.
     *
     * @return numéro de l'étape
     */
    public int getStepNum() {
        return this.stepNum;
    }

    /**
     * Définit le numéro de l'étape actuelle.
     *
     * @param step nouveau numéro de l'étape
     */
    public void setStepNum(int step) {
        this.stepNum = step;
    }

    /**
     * Retourne la difficulté de l'étape actuelle.
     *
     * @return difficulté de l'étape
     */
    public int getStepDiff() {
        return this.stepDiff;
    }

    /**
     * Définit la difficulté de l'étape actuelle.
     *
     * @param step nouvelle difficulté
     */
    public void setStepDiff(int step) {
        this.stepDiff = step;
    }

    /**
     * Change l'étape actuelle en fonction d'un numéro de niveau et d'une difficulté.
     *
     * @param niv  numéro de l'étape
     * @param diff difficulté de l'étape
     */
    public void changerNiveau(int niv, int diff) {
        this.setStep(Step.fromLevelAndDifficulty(niv, diff));
    }
}

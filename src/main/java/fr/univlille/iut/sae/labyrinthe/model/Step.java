package fr.univlille.iut.sae.labyrinthe.model;

/**
 * Enumération représentant les étapes (levels) et leurs difficultés pour la génération
 * du labyrinthe.
 *
 * Chaque constante contient :
 * - le numéro d'étape (step)
 * - la difficulté (diff) : 1 = facile, 2 = moyen, 3 = difficile
 * - le pourcentage de murs à générer (percentWall)
 * - la largeur (width) et la hauteur (height) du labyrinthe
 * - une description textuelle lisible (toString)
 */
public enum Step {
    STEP1_EASY(1, 1, 90, 20, 10, "étape 1, niveau facile"),
    STEP1_MEDIUM(1, 2, 95, 30, 15,"étape 1, niveau moyen"),
    STEP1_HARD(1, 3, 100, 30, 20,"étape 1, niveau difficile"),

    STEP2_EASY(2, 1, 80, 30, 30,"étape 2, niveau facile"),
    STEP2_MEDIUM(2, 2, 90, 35, 35,"étape 2, niveau moyen"),
    STEP2_HARD(2, 3, 95, 40, 40,"étape 2, niveau difficile"),

    STEP3_EASY(3, 1, 80, 30, 30,"étape 3, niveau facile"),
    STEP3_MEDIUM(3, 2, 90, 35, 35,"étape 3, niveau moyen"),
    STEP3_HARD(3, 3, 100, 40, 40,"étape 3, niveau difficile"),

    // Jalon 2
    STEP4_EASY(4, 1, 100, 20, 10, "étape 4, niveau facile"),
    STEP4_MEDIUM(4, 2,100, 20, 15,"étape 4, niveau moyen"),
    STEP4_HARD(4, 3, 100, 20, 20,"étape 4, niveau difficile"),

    STEP5_EASY(5, 1, 100, 30, 30,"étape 5, niveau facile"),
    STEP5_MEDIUM(5, 2, 100, 35, 35,"étape 5, niveau moyen"),
    STEP5_HARD(5, 3, 100, 100, 30,"étape 5, niveau difficile"),

    STEP6_EASY(6, 1, 100, 35, 35,"étape 6, niveau facile"),
    STEP6_MEDIUM(6, 2, 100, 50, 45,"étape 6, niveau moyen"),
    STEP6_HARD(6, 3, 100, 100, 50,"étape 6, niveau difficile");

    /**
     * Numéro de l'étape.
     */
    private int step;

    /**
     * Difficulté : 1 => facile, 2 => moyen, 3 => difficile.
     */
    private int diff;

    /**
     * Pourcentage de murs lors de la génération du labyrinthe.
     */
    private int percentWall;

    /**
     * Largeur du labyrinthe pour cette configuration.
     */
    private int width;

    /**
     * Hauteur du labyrinthe pour cette configuration.
     */
    private int height;

    /**
     * Description textuelle de la configuration.
     */
    private String toString;

    /**
     * Constructeur interne de l'enum.
     *
     * @param niveau     numéro d'étape
     * @param diff       difficulté (1=facile,2=moyen,3=difficile)
     * @param percentWall pourcentage de murs
     * @param width      largeur du labyrinthe
     * @param height     hauteur du labyrinthe
     * @param toString   description lisible
     */
    Step(int niveau, int diff, int percentWall, int width, int height, String toString) {
        this.step = niveau;
        this.diff = diff;
        this.percentWall = percentWall;
        this.width = width;
        this.height = height;
        this.toString = toString;
    }

    /**
     * Recherche une constante Step à partir du numéro d'étape et de la difficulté.
     * Si aucune constante ne correspond, retourne STEP1_EASY par défaut.
     *
     * @param niveau numéro d'étape attendu
     * @param diff   difficulté attendue
     * @return la constante Step correspondante ou STEP1_EASY si introuvable
     */
    public static Step fromLevelAndDifficulty(int niveau, int diff) {
        try {
            for (Step s : Step.values()) {
                if (s.getStep() == niveau && s.getDiff() == diff) {
                    return s;
                }
            }
            // Valeur par défaut si non trouvé
            return STEP1_EASY;
        } catch(Exception e) {
            System.out.println("Error : " + e.getMessage());
            // Valeur par défaut si erreur
            return STEP1_EASY;
        }
        
    }

    /**
     * Retourne le numéro d'étape.
     *
     * @return numéro d'étape
     */
    public int getStep() {
        return this.step;
    }

    /**
     * Retourne la difficulté.
     *
     * @return difficulté (1=facile,2=moyen,3=difficile)
     */
    public int getDiff() {
        return this.diff;
    }

    /**
     * Retourne le pourcentage de murs.
     *
     * @return pourcentage de murs
     */
    public int getPercentWall() {
        return this.percentWall;
    }

    /**
     * Retourne la largeur du labyrinthe pour cette configuration.
     *
     * @return largeur
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Retourne la hauteur du labyrinthe pour cette configuration.
     *
     * @return hauteur
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Retourne la description textuelle de la configuration.
     *
     * @return description lisible
     */
    public String getToString() {
        return toString;
    }

}

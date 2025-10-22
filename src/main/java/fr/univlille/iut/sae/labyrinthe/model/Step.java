package fr.univlille.iut.sae.labyrinthe.model;
public enum Step {
    STEP1_EASY(1, 1, 20, 10, 10, "étape 1, niveau facile"),
    STEP1_MEDIUM(1, 2, 40, 25, 15,"étape 1, niveau moyen"),
    STEP1_HARD(1, 3, 60, 30, 15,"étape 1, niveau difficile"),
    STEP2_EASY(2, 1, 20, 40, 40,"étape 2, niveau facile"),
    STEP2_MEDIUM(2, 2, 40, 40, 40,"étape 2, niveau moyen"),
    STEP2_HARD(2, 3, 60, 40, 40,"étape 2, niveau difficile");

    private int step;
    private int diff; /* 1 => facile, 2 => Moyen, 3 => diff */

    private int percentWall;
    private int width;
    private int height;
    private String toString;

    Step(int niveau, int diff, int percentWall, int width, int height, String toString) {
        this.step = niveau;
        this.diff = diff;
        this.percentWall = percentWall;
        this.width = width;
        this.height = height;
    }

    // Méthode factory pour trouver un Step par niveau et difficulté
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
            // Valeur par défaut si non trouvé
            return STEP1_EASY;
        }
        
    }

    public int getStep() {
        return this.step;
    }

    public int getDiff() {
        return this.diff;
    }

    public int getPercentWall() {
        return this.percentWall;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public String getToString() {
        return toString;
    }

}

package main.java.fr.univlille.iut.sae.labyrinthe.model;
public enum Step {
    STEP1_EASY(1, 1, 20, 20, 20),
    STEP1_MEDIUM(1, 2, 40, 20, 20),
    STEP1_HARD(1, 3, 60, 20, 20),
    STEP2_EASY(2, 1, 20, 40, 40),
    STEP2_MEDIUM(2, 2, 40, 40, 40),
    STEP2_HARD(2, 3, 60, 40, 40);

    private int step;
    private int diff; /* 1 => facile, 2 => Moyen, 3 => diff */

    private int percentWall;
    private int width;
    private int height;

    Step(int niveau, int diff, int percentWall, int width, int height) {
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

}

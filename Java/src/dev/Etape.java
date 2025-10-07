package dev;

public enum Etape {
    ETAPE_1_FACILE(20, 20, 20),
    ETAPE_1_MOYEN(50, 30, 30),
    ETAPE_1_DIFFICILE(80,50,50),
    ETAPE_2_FACILE(20, 40, 30),
    ETAPE_2_MOYEN(50, 60, 50),
    ETAPE_2_DIFFICILE(80,100,90);


    private int pourcentageMur;
    private int width;
    private int heigth;

    Etape(int pourcentageMur, int width, int heigth) {
        this.pourcentageMur = pourcentageMur;
        this.width = width;
        this.heigth = heigth;
    }

    public int getPourcentageMur() {
        return this.pourcentageMur;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeigth() {
        return this.heigth;
    }

}

package model;

public enum Step {
    STEP1_EASY(20, 20, 20),
    STEP1_MEDIUM(50, 30, 30),
    STEP1_HARD(80,50,50),
    STEP2_EASY(20, 40, 30),
    STEP2_MEDIUM(50, 60, 50),
    STEP3_HARD(80,100,90);


    private int percentWall;
    private int width;
    private int heigth;

    Step(int percentWall, int width, int heigth) {
        this.percentWall = percentWall;
        this.width = width;
        this.heigth = heigth;
    }

    public int getPercentWall() {
        return this.percentWall;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeigth() {
        return this.heigth;
    }

}

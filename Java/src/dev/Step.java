package dev;

public enum Step {
    STEP1_EASY(20, 20, 20),
    STEP1_MEDIUM(50, 30, 30),
    STEP1_HARD(80,50,50),
    STEP2_EASY(20, 40, 30),
    STEP2_MEDIUM(50, 60, 50),
    STEP3_HARD(80,100,90);


    private int PercentWall;
    private int width;
    private int heigth;

    Step(int PercentWall, int width, int heigth) {
        this.PercentWall = PercentWall;
        this.width = width;
        this.heigth = heigth;
    }

    public int getPercentWall() {
        return this.PercentWall;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeigth() {
        return this.heigth;
    }

}

package dev;

public class Cellule {
    private int x;
    private int y;
    private boolean isWall = true;

    public Cellule(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public boolean isWall() {
        return this.isWall;
    }
    public void setWall(boolean isWall) {
        this.isWall = isWall;
    }

    public String toString() {
        return isWall ? "#" : " ";
    }
}

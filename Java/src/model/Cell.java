package model;

public enum Cell {
    WALL("wall"),
    PATH("path"),
    START("start"),
    END("end"),
    OBSTACLE("obstacle"),
    ITEM("item");

    private String type;

    Cell(String type) {
        this.type = type;
    }
}

package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.model.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class MazeViewWindowFX {

    private final Maze model;
    private final StackPane container;

    public MazeViewWindowFX(Maze model, StackPane container) {
        this.model = model;
        this.container = container;
    }

    public void update() {
        container.getChildren().clear();

        int px = model.getPlayer().getX();
        int py = model.getPlayer().getY();

        GridPane grid = new GridPane();
        grid.setHgap(2);
        grid.setVgap(2);

        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                int x = px + dx;
                int y = py + dy;

                Rectangle cell = new Rectangle(30, 30);
                if (x < 0 || y < 0 || x >= model.getWidth() || y >= model.getHeight()) {
                    cell.setFill(Color.GRAY);
                } else {
                    String type = model.getGrid()[y][x].getType();
                    if (Cellule.WALL_TYPE.equals(type)) {
                        cell.setFill(Color.BLACK);
                    } else if (Cellule.END_TYPE.equals(type)) {
                        cell.setFill(Color.GOLD);
                    } else if (x == px && y == py) {
                        cell.setFill(Color.BLUE);
                    } else {
                        cell.setFill(Color.WHITE);
                        cell.setStroke(Color.BLACK);
                        cell.setStrokeWidth(1);
                    }
                }

                grid.add(cell, dx + 1, dy + 1);
            }
        }

        container.getChildren().add(grid);
    }
}

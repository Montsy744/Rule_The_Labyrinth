package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class MazeViewWindowFX implements MazeObserver{

    private final Maze model;
    private final StackPane container;
    private final Image wallImage;

    public MazeViewWindowFX(Maze model, StackPane container) {
        this.model = model;
        this.model.addObserver(this); // S'enregistrer comme observer
        this.container = container;
        // Charger l'image 
        Image tmp;
        try {
            tmp = new Image(getClass().getResource("/fr/univlille/iut/sae/labyrinthe/asset/wall.png").toExternalForm());
        } catch (Exception e) {
            tmp = null; // fallback vers couleur si image non trouvée
        }
        this.wallImage = tmp;
    }

    public void dessiner() {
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

                String type = model.getGrid()[y][x].getType();
                Rectangle cell = new Rectangle(30, 30);

                if (Cellule.WALL_TYPE.equals(type)) {
                    cell.setFill(Color.web("#403618"));
                } else if (Cellule.END_TYPE.equals(type)) {
                    cell.setFill(Color.web("#78DAED"));
                } else {
                    cell.setFill(Color.web("#68603B"));
                }

                if (x == px && y == py) {
                    javafx.scene.shape.Circle circle = new javafx.scene.shape.Circle(8, Color.web("#0D4C2B"));

                    StackPane playerPane = new StackPane();
                    playerPane.getChildren().addAll(cell, circle);

                    grid.add(playerPane, dx + 1, dy + 1);
                } else {
                    grid.add(cell, dx + 1, dy + 1);
                }

            }
        }
        container.getChildren().add(grid);
    }

    @Override
    public void update() {
        dessiner();
    }
}

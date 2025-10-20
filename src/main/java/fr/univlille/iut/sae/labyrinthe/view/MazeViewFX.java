package fr.univlille.iut.sae.labyrinthe.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Cellule;

public class MazeViewFX extends Canvas{
    private final Maze model;
    private static final double TAILLE_CELLULE = 12.0;

    public MazeViewFX(Maze model) {
        this.model = model;

        setWidth(this.model.getWidth() * TAILLE_CELLULE);
        setHeight(this.model.getHeight() * TAILLE_CELLULE);
        
        dessiner();
    }

    public void dessiner() {
        GraphicsContext gc = getGraphicsContext2D();
        int w = model.getWidth();
        int h = model.getHeight();

        // Effacer le canvas
        gc.clearRect(0, 0, getWidth(), getHeight());

        for (int x = 0; x < h; x++) {
            for (int y = 0; y < w; y++) {
                double posX = x * TAILLE_CELLULE;
                double posY = y * TAILLE_CELLULE;
                
                Cellule cellule = model.getGrid()[x][y];

                if (cellule.getType().equals(Cellule.WALL_TYPE)) {
                    // Dessiner un mur (noir)
                    gc.setFill(Color.BLACK);
                    gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
                } else if (cellule.getType().equals(Cellule.END_TYPE)) {
                    // Dessiner la sortie (vert)
                    gc.setFill(Color.GREEN);
                    gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
                } else {
                    // Dessiner un passage (blanc)
                    gc.setFill(Color.WHITE);
                    gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
                }
                
                // Dessiner le joueur
                if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                    gc.setFill(Color.BLUE);
                    gc.fillOval(posX + 2, posY + 2, TAILLE_CELLULE - 4, TAILLE_CELLULE - 4);
                }
            }
        }
    }
}

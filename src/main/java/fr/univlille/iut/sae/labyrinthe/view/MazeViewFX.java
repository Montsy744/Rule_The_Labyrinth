package fr.univlille.iut.sae.labyrinthe.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Cellule;

public class MazeViewFX extends Canvas{
    private final Maze model;
    private static final double TAILLE_CELLULE = 10.0;
    private double coef_taille;

    public MazeViewFX(Maze model, boolean isVueWindow) {
        this.model = model;

        coef_taille = 1.0 - Math.max(0.0, Math.max(this.model.getWidth()-40, this.model.getHeight()-40)) * 0.01;
        if (this.coef_taille < 0.5) this.coef_taille = 0.5;

        setWidth(this.model.getWidth() * TAILLE_CELLULE * coef_taille);
        setHeight(this.model.getHeight() * TAILLE_CELLULE * coef_taille);
        
        if (isVueWindow) {
            dessinerSansPerso();
        } else {
            dessiner();
        }
        
    }

    public MazeViewFX(Maze model) {
        this(model, false);
    }


    public void dessiner() {
        GraphicsContext gc = getGraphicsContext2D();
        int w = model.getWidth();
        int h = model.getHeight();
        
        double tailleCellule = TAILLE_CELLULE * this.coef_taille;

        // Effacer le canvas
        gc.clearRect(0, 0, getWidth(), getHeight());

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                double posX = x * tailleCellule;
                double posY = y * tailleCellule;

                Cellule cellule = model.getGrid()[y][x];

                if (cellule.getType().equals(Cellule.WALL_TYPE)) {
                    // Dessiner un mur (noir)
                    gc.setFill(Color.web("#403618"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                } else if (cellule.getType().equals(Cellule.END_TYPE)) {
                    // Dessiner la sortie (vert)
                    gc.setFill(Color.web("#78DAED"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                } else {
                    // Dessiner un passage (blanc)
                    gc.setFill(Color.web("#68603B"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                }

                // Dessiner le joueur
                if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                    gc.setFill(Color.web("#0D4C2B"));
                    double joueurTaille = tailleCellule * 0.75;
                    gc.fillOval(posX + (tailleCellule - joueurTaille) / 2,
                                posY + (tailleCellule - joueurTaille) / 2,
                                joueurTaille,
                                joueurTaille);
                }
            }
        }
    }

    public void dessinerSansPerso() {
        GraphicsContext gc = getGraphicsContext2D();
        int w = model.getWidth();
        int h = model.getHeight();
        
        double tailleCellule = TAILLE_CELLULE * this.coef_taille;

        // Effacer le canvas
        gc.clearRect(0, 0, getWidth(), getHeight());

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                double posX = x * tailleCellule;
                double posY = y * tailleCellule;

                Cellule cellule = model.getGrid()[y][x];

                if (cellule.getType().equals(Cellule.WALL_TYPE)) {
                    gc.setFill(Color.web("#403618"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                } else if (cellule.getType().equals(Cellule.END_TYPE)) {
                    gc.setFill(Color.web("#78DAED"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                } else {
                    gc.setFill(Color.web("#68603B"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                }

                // Dessiner le joueur en temps que chemin
                if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                    gc.setFill(Color.web("#68603B"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                }
            }
        }
    }
    /*
        public void dessiner() {
        GraphicsContext gc = getGraphicsContext2D();
        int w = model.getWidth();
        int h = model.getHeight();

        // Effacer le canvas
        gc.clearRect(0, 0, getWidth(), getHeight());

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                double posX = x * TAILLE_CELLULE;
                double posY = y * TAILLE_CELLULE;
                
                Cellule cellule = model.getGrid()[y][x];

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
                    gc.fillOval(posX + 2, posY + 2, TAILLE_CELLULE*0.75 , TAILLE_CELLULE*0.75);
                }
            }
        }
    }
    */
}

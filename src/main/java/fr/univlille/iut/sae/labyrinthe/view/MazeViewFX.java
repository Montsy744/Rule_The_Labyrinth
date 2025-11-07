package fr.univlille.iut.sae.labyrinthe.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;

public class MazeViewFX extends Canvas implements MazeObserver {
    private final Maze model;
    private static final double TAILLE_CELLULE = 10.0;
    private double coef_taille;
    private boolean isVueWindow;
    private final Image wallImage;
    private final Image playerImage;
    private final Image doorImage;

    public MazeViewFX(Maze model, boolean isVueWindow) {
        this.model = model;
        this.model.addObserver(this); // S'enregistrer comme observer

        this.isVueWindow = isVueWindow;

        coef_taille = 3.0 - Math.max(this.model.getWidth(), this.model.getHeight()) * 0.036;
        if (this.coef_taille < 0.5)
            this.coef_taille = 0.5;

        setWidth(this.model.getWidth() * TAILLE_CELLULE * coef_taille);
        setHeight(this.model.getHeight() * TAILLE_CELLULE * coef_taille);

        // Charger l'image
        Image tmp;
        try {
            tmp = new Image(getClass().getResource("/fr/univlille/iut/sae/labyrinthe/asset/wall.png").toExternalForm());
        } catch (Exception e) {
            tmp = null; // fallback vers couleur si image non trouvée
        }
        this.wallImage = tmp;

        try {
            tmp = new Image(getClass().getResource("/fr/univlille/iut/sae/labyrinthe/asset/player/player.png")
                    .toExternalForm());
        } catch (Exception e) {
            tmp = null;
        }
        this.playerImage = tmp;
         
        try {
            tmp = new Image(getClass().getResource("/fr/univlille/iut/sae/labyrinthe/asset/door.png")
                    .toExternalForm());
        } catch (Exception e) {
            tmp = null;
        }
        this.doorImage = tmp;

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
                    if (wallImage != null) {
                        gc.drawImage(wallImage, posX, posY, tailleCellule, tailleCellule);
                    } else {
                        gc.setFill(Color.web("#403618"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                } else if (cellule.getType().equals(Cellule.END_TYPE)) {
                    if (doorImage != null) {
                        gc.drawImage(doorImage, posX, posY, tailleCellule, tailleCellule);
                    } else { 
                        gc.setFill(Color.web("#78DAED"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                } else {
                    // Dessiner un passage (blanc)
                    gc.setFill(Color.web("#68603B"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                }

                // Dessiner le joueur
                if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                    double joueurTaille = tailleCellule * 0.75;
                    if (playerImage != null) {
                        gc.drawImage(playerImage, posX ,
                                posY,
                                tailleCellule,
                                tailleCellule);
                    } else {
                        gc.setFill(Color.web("#0D4C2B"));
                        gc.fillOval(posX + (tailleCellule - joueurTaille) / 2,
                                posY + (tailleCellule - joueurTaille) / 2,
                                joueurTaille,
                                joueurTaille);
                    }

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
                    if (wallImage != null) {
                        gc.drawImage(wallImage, posX, posY, tailleCellule, tailleCellule);
                    } else {
                        gc.setFill(Color.web("#403618"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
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

    @Override
    public void update() {
        if (isVueWindow) {
            dessinerSansPerso();
        } else {
            dessiner();
        }
    }

}

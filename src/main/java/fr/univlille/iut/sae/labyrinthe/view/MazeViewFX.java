package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ItemCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ObstacleCellule;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class MazeViewFX extends Canvas implements MazeObserver {
    private final Maze model;
    private static final double TAILLE_CELLULE = 10.0;
    private double coef_taille;
    private boolean isVueWindow;
    private  Image wallImage;
    private  Image playerImage;
    private  Image doorImage;
    private Image chestImage;
    private Image chestOpenImage;
    private Image doorOpenImage;

    private final ImageLoader imageLoader = new ImageLoader();
    
    

    public MazeViewFX(Maze model, boolean isVueWindow) {
        this.model = model;
        this.model.addObserver(this); // S'enregistrer comme observer

        this.isVueWindow = isVueWindow;

        coef_taille = 3.0 - Math.max(this.model.getHeight() * 0.034, this.model.getWidth() * 0.012);

        if (this.coef_taille < 0.5)
            this.coef_taille = 0.5;

        setWidth(this.model.getWidth() * TAILLE_CELLULE * coef_taille);
        setHeight(this.model.getHeight() * TAILLE_CELLULE * coef_taille);

        // Charger les images
        this.wallImage   = imageLoader.getImage("wall.png");
        this.playerImage = imageLoader.getImage("player1.png");
        this.doorImage   = imageLoader.getImage("door.png");
        this.doorOpenImage = imageLoader.getImage("doorOpen.png");
        this.chestImage = imageLoader.getImage("chestClose.png");
        this.chestOpenImage = imageLoader.getImage("chestOpen.png");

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
                    dessinerMur(gc, posX, posY, tailleCellule);
                } else if (cellule.getType().equals(Cellule.END_TYPE)) {
                    if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                        if (doorImage != null) {
                            gc.setFill(Color.web("#000000"));
                            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                            gc.drawImage(doorOpenImage, posX, posY, tailleCellule, tailleCellule);
                        } else { 
                            gc.setFill(Color.web("#78DAED"));
                            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        }
                    } else  {
                        dessinerEnd(gc, posX, posY, tailleCellule);
                    }
                } else if (cellule.getType().equals(Cellule.ITEM_TYPE)) {
                    ItemCellule temp = (ItemCellule) cellule;
                    if (temp.getItemName().isCollected()){
                        gc.setFill(Color.web("#68603B"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }else if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                        if(chestOpenImage != null) {
                            gc.setFill(Color.web("#68603B"));
                            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                            gc.drawImage(chestOpenImage, posX, posY, tailleCellule, tailleCellule);
                        } else { 
                            gc.setFill(Color.GOLD);
                            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        }
                    } else {
                        if (chestImage != null) {
                            gc.setFill(Color.web("#68603B"));
                            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                            gc.drawImage(chestImage, posX, posY, tailleCellule, tailleCellule);
                        } else { 
                            gc.setFill(Color.GOLD);
                            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        }
                    }
                    
                } else if (cellule.getType().equals(Cellule.OBSTACLE_TYPE)) {
                    ObstacleCellule obsCell = (ObstacleCellule) cellule;
                    Image obsImage = imageLoader.getImage(obsCell.getObstacle().getType().getSymbol());
                    if (obsImage != null) {
                        gc.setFill(Color.web("#00271F"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        
                        // Augmenter la taille de l'image 
                        double facteur = 1.2; 
                        double nouvelletaille = tailleCellule * facteur;
                        double offset = (tailleCellule - nouvelletaille) / 2; // Pour centrer l'image
                        
                        gc.drawImage(obsImage, posX + offset, posY + offset, nouvelletaille, nouvelletaille);
                    } else { 
                        gc.setFill(Color.RED);
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                } else {
                    // Dessiner un passage normal
                    gc.setFill(Color.web("#68603B"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                }

                // Dessiner le joueur
                if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                    double joueurTaille = tailleCellule * 0.75;
                    String playerImagePath = model.getPlayer().getCharacterImage();
                    if (playerImagePath != null) {
                        playerImage = imageLoader.getImage(playerImagePath);
                        gc.drawImage(playerImage, posX, posY, tailleCellule, tailleCellule);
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
                    dessinerMur(gc, posX, posY, tailleCellule);
                } else if (cellule.getType().equals(Cellule.END_TYPE)) {
                    if (doorImage != null) {
                        gc.setFill(Color.web("#000000"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        gc.drawImage(doorImage, posX, posY, tailleCellule, tailleCellule);
                    } else { 
                        gc.setFill(Color.web("#78DAED"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                } else if (cellule.getType().equals(Cellule.ITEM_TYPE)) {
                    if (chestImage != null) {
                        gc.setFill(Color.web("#68603B"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        gc.drawImage(chestImage, posX, posY, tailleCellule, tailleCellule);
                    } else { 
                        gc.setFill(Color.GOLD);
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                } else if (cellule.getType().equals(Cellule.OBSTACLE_TYPE)) {
                    ObstacleCellule obsCell = (ObstacleCellule) cellule;
                    Image obsImage = imageLoader.getImage(obsCell.getObstacle().getType().getSymbol());
                    if (obsImage != null) {
                        gc.setFill(Color.web("#00271F"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        
                        // Augmenter la taille de l'image 
                        double facteur = 1.2; 
                        double nouvelletaille = tailleCellule * facteur;
                        double offset = (tailleCellule - nouvelletaille) / 2; // Pour centrer l'image
                        
                        gc.drawImage(obsImage, posX + offset, posY + offset, nouvelletaille, nouvelletaille);
                    } else { 
                        gc.setFill(Color.RED);
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                } else {
                    gc.setFill(Color.web("#68603B"));
                    gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                }
            }
        }
    }

    public void dessinerMur(GraphicsContext gc, double posX, double posY, double tailleCellule) {
        if (wallImage != null) {
            gc.drawImage(wallImage, posX, posY, tailleCellule, tailleCellule);
        } else {
            gc.setFill(Color.web("#403618"));
            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
        }
    }

    public void dessinerEnd(GraphicsContext gc, double posX, double posY, double tailleCellule) {
        if (doorImage != null) {
            gc.setFill(Color.web("#000000"));
            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
            gc.drawImage(doorImage, posX, posY, tailleCellule, tailleCellule);
        } else { 
            gc.setFill(Color.web("#78DAED"));
            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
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

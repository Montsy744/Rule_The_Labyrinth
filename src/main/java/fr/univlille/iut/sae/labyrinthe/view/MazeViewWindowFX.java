package fr.univlille.iut.sae.labyrinthe.view;

import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ItemCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ObstacleCellule;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class MazeViewWindowFX implements MazeObserver {
    private final Maze model;
    private final StackPane container;
    private final Canvas canvas;
    private static final double TAILLE_CELLULE = 30.0;
    private static final double GAP = 2.0;
    
    // Images
    private Image wallImage;
    private Image playerImage;
    private Image doorImage;
    private Image chestImage;
    private Image chestOpenImage;
    private Image doorOpenImage;
    private Image obsImage;
    
    private final ImageLoader imageLoader = new ImageLoader();

    public MazeViewWindowFX(Maze model, StackPane container) {
        this.model = model;
        this.model.addObserver(this);
        this.container = container;
        
        // Créer le canvas (3x3 cellules + gaps)
        double canvasSize = 3 * TAILLE_CELLULE + 2 * GAP;
        this.canvas = new Canvas(canvasSize, canvasSize);
        
        // Charger les images
        this.wallImage = imageLoader.getImage("wall.png");
        this.playerImage = imageLoader.getImage("player1.png");
        this.doorImage = imageLoader.getImage("door.png");
        this.doorOpenImage = imageLoader.getImage("doorOpen.png");
        this.chestImage = imageLoader.getImage("chestClose.png");
        this.chestOpenImage = imageLoader.getImage("chestOpen.png");
        
        container.getChildren().add(canvas);
        dessiner();
    }

    public void dessiner() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        int px = model.getPlayer().getX();
        int py = model.getPlayer().getY();
        
        // Effacer le canvas
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        
        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                int x = px + dx;
                int y = py + dy;
                
                // Calculer la position sur le canvas
                double posX = (dx + 1) * (TAILLE_CELLULE + GAP);
                double posY = (dy + 1) * (TAILLE_CELLULE + GAP);
                
                Cellule cellule = model.getGrid()[y][x];
                String type = cellule.getType();
                
                // Gestion des différents types de cellules
                if (Cellule.WALL_TYPE.equals(type)) {
                    dessinerMur(gc, posX, posY);
                    
                } else if (Cellule.END_TYPE.equals(type)) {
                    if (x == px && y == py) {
                        dessinerEndOuvert(gc, posX, posY);
                    } else {
                        dessinerEnd(gc, posX, posY);
                    }
                    
                } else if (Cellule.ITEM_TYPE.equals(type)) {
                    ItemCellule itemCell = (ItemCellule) cellule;
                    if (itemCell.getItemName().isCollected()) {
                        gc.setFill(Color.web("#68603B"));
                        gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
                    } else if (x == px && y == py) {
                        dessinerChestOuvert(gc, posX, posY);
                    } else {
                        dessinerChest(gc, posX, posY);
                    }
                    
                } else if (Cellule.OBSTACLE_TYPE.equals(type)) {
                    ObstacleCellule obsCell = (ObstacleCellule) cellule;
                    obsImage = imageLoader.getImage(obsCell.getObstacle().getType().getSymbol());
                    
                    if (obsCell.getObstacle().isTraversed()) {
                        gc.setFill(Color.web("#68603B"));
                        gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
                    } else {
                        dessinerObstacle(gc, posX, posY);
                    }
                    
                } else {
                    // Passage normal
                    gc.setFill(Color.web("#68603B"));
                    gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
                }
                
                // Dessiner le joueur
                if (x == px && y == py) {
                    double joueurTaille = TAILLE_CELLULE * 0.75;
                    if(cellule.getType().equals(Cellule.END_TYPE)) {
                        Image playerBack;
                        if(model.getPlayer().getCharacterImage().contains("player1")) {
                            playerBack = imageLoader.getImage("player1Back.png");
                        } else if (model.getPlayer().getCharacterImage().contains("player2")) {
                            playerBack = imageLoader.getImage("player2Back.png");
                        } else {
                            playerBack = imageLoader.getImage("player3Back.png");
                        } 
                        if(playerBack != null) {
                            gc.drawImage(playerBack, posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
                        } else  {
                            dessinerPlayer(gc, posX, posY, TAILLE_CELLULE, joueurTaille);
                        }
                    } else {
                        dessinerPlayer(gc, posX, posY, TAILLE_CELLULE   , joueurTaille);
                    }
                }
            }
        }
    }
    
    private void dessinerMur(GraphicsContext gc, double posX, double posY) {
        if (wallImage != null) {
            gc.drawImage(wallImage, posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        } else {
            gc.setFill(Color.web("#403618"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        }
    }
    
    private void dessinerEnd(GraphicsContext gc, double posX, double posY) {
        if (doorImage != null) {
            gc.setFill(Color.web("#000000"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
            gc.drawImage(doorImage, posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        } else {
            gc.setFill(Color.web("#78DAED"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        }
    }
    
    private void dessinerEndOuvert(GraphicsContext gc, double posX, double posY) {
        if (doorOpenImage != null) {
            gc.setFill(Color.web("#000000"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
            gc.drawImage(doorOpenImage, posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        } else {
            gc.setFill(Color.web("#78DAED"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        }
    }
    
    private void dessinerChest(GraphicsContext gc, double posX, double posY) {
        if (chestImage != null) {
            gc.setFill(Color.web("#68603B"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
            gc.drawImage(chestImage, posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        } else {
            gc.setFill(Color.GOLD);
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        }
    }
    
    private void dessinerChestOuvert(GraphicsContext gc, double posX, double posY) {
        if (chestOpenImage != null) {
            gc.setFill(Color.web("#68603B"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
            gc.drawImage(chestOpenImage, posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        } else {
            gc.setFill(Color.GOLD);
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        }
    }
    
    private void dessinerObstacle(GraphicsContext gc, double posX, double posY) {
        if (obsImage != null) {
            gc.setFill(Color.web("#00271F"));
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
            
            // Augmenter la taille de l'image
            double facteur = 1.2;
            double nouvelleTaille = TAILLE_CELLULE * facteur;
            double offset = (TAILLE_CELLULE - nouvelleTaille) / 2;
            
            gc.drawImage(obsImage, posX + offset, posY + offset, nouvelleTaille, nouvelleTaille);
        } else {
            gc.setFill(Color.RED);
            gc.fillRect(posX, posY, TAILLE_CELLULE, TAILLE_CELLULE);
        }
    }
    
    public void dessinerPlayer(GraphicsContext gc, double posX, double posY, double tailleCellule, double joueurTaille) {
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

    @Override
    public void update() {
        dessiner();
    }
}
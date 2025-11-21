package fr.univlille.iut.sae.labyrinthe.view;

import java.util.Arrays;
import java.util.Stack;

import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Position;
import fr.univlille.iut.sae.labyrinthe.model.cellule.Cellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ItemCellule;
import fr.univlille.iut.sae.labyrinthe.model.cellule.ObstacleCellule;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class MazeViewMapFX extends Canvas implements MazeObserver {
    private final Maze model;
    private static final double TAILLE_CELLULE = 10.0;
    private double coef_taille;
    private Image wallImage;
    private Image playerImage;
    private Image doorImage;
    private Image mistImage;
    private Image chestImage;
    private Image chestOpenImage;
    private Image doorOpenImage;
    private Image obsImage;

    private final ImageLoader imageLoader = new ImageLoader();

    public MazeViewMapFX(Maze model) {
        this.model = model;
        this.model.addObserver(this); // S'enregistrer comme observer

        coef_taille = 3.0 - Math.max(this.model.getHeight() * 0.034, this.model.getWidth() * 0.012);

        if (this.coef_taille < 0.5)
            this.coef_taille = 0.5;

        setWidth(this.model.getWidth() * TAILLE_CELLULE * coef_taille);
        setHeight(this.model.getHeight() * TAILLE_CELLULE * coef_taille);

        // Charger les images
        this.mistImage   = imageLoader.getImage("brume.png");
        this.wallImage   = imageLoader.getImage("wall.png");
        this.playerImage = imageLoader.getImage("player1.png");
        this.doorImage   = imageLoader.getImage("door.png");
        this.doorOpenImage = imageLoader.getImage("doorOpen.png");
        this.chestImage = imageLoader.getImage("chestClose.png");
        this.chestOpenImage = imageLoader.getImage("chestOpen.png");
        

        initiateModel();
        update();
    }

    @Override
    public void update() {
        marqueNewCellule();
        dessinerMap();
    }

    public void dessinerMap() {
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
                if (cellule.isMarqued()) {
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
                            dessinerChest(gc, posX, posY, tailleCellule);
                        }
                    } else if (cellule.getType().equals(Cellule.OBSTACLE_TYPE)) {
                        ObstacleCellule obsCell = (ObstacleCellule) cellule;
                        obsImage = imageLoader.getImage(obsCell.getObstacle().getType().getSymbol());
                        if(obsCell.getObstacle().isTraversed()) {
                            gc.setFill(Color.web("#68603B"));
                            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                        } else {
                            dessinerObstacle(gc, posX, posY, tailleCellule);
                        }
                    }else {
                        gc.setFill(Color.web("#68603B"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                } else {
                    if (mistImage != null) {
                        gc.drawImage(mistImage, posX, posY, tailleCellule, tailleCellule);
                    } else {
                        gc.setFill(Color.web("#A9A9A9"));
                        gc.fillRect(posX, posY, tailleCellule, tailleCellule);
                    }
                }
                // Dessiner le joueur
                if (model.getPlayer().getX() == x && model.getPlayer().getY() == y) {
                    double joueurTaille = tailleCellule * 0.75;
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
                            gc.drawImage(playerBack, posX, posY, tailleCellule, tailleCellule);
                        } else  {
                            dessinerPlayer(gc, posX, posY, tailleCellule, joueurTaille);
                        }
                    } else {
                        dessinerPlayer(gc, posX, posY, tailleCellule, joueurTaille);
                    }


                }
            }
        }
    }

    public void initiateModel() {
        Cellule[][] grid = this.model.getGrid();
        for (int i = 0; i < grid.length; i++) {
            for (Cellule c : grid[i]) {
                c.setMarqued(false);
            }
        }
        marqueNewCellule();
    }

    private void marqueNewCellule() {
        Position pos = this.model.getPlayer().getPos();
        Cellule[][] grid = this.model.getGrid();
        Stack<Position> pile = new Stack<>();

        int i = 0;
        pile.push(pos);
        while (!pile.isEmpty() && i < 2) {
            Position p = pile.pop();
            for (Position neighbor : Arrays.asList(
                    new Position(p.getX() - 1, p.getY()),
                    new Position(p.getX() - 1, p.getY() + 1),
                    new Position(p.getX() - 1, p.getY() - 1),
                    new Position(p.getX() + 1, p.getY()),
                    new Position(p.getX() + 1, p.getY() - 1),
                    new Position(p.getX() + 1, p.getY() + 1),
                    new Position(p.getX(), p.getY() - 1),
                    new Position(p.getX(), p.getY() + 1))) {
                int x = neighbor.getX();
                int y = neighbor.getY();
                if (x >= 0 && x < grid[0].length &&
                        y >= 0 && y < grid.length &&
                        (grid[y][x].getType().equals(Cellule.PATH_TYPE) || 
                        grid[y][x].getType().equals(Cellule.END_TYPE)) ||
                        grid[y][x].getType().equals(Cellule.OBSTACLE_TYPE) ||
                        grid[y][x].getType().equals(Cellule.ITEM_TYPE) &&
                        !grid[y][x].isMarqued()) {
                    grid[y][x].setMarqued(true);
                    pile.push(neighbor);
                } else if (x >= 0 && x < grid[0].length &&
                        y >= 0 && y < grid.length &&
                        grid[y][x].getType().equals(Cellule.WALL_TYPE) &&
                        !grid[y][x].isMarqued()) {
                    grid[y][x].setMarqued(true);
                }
            }
            i++;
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

    public void dessinerChest(GraphicsContext gc, double posX, double posY, double tailleCellule) {
        if (chestImage != null) {
            gc.setFill(Color.web("#68603B"));
            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
            gc.drawImage(chestImage, posX, posY, tailleCellule, tailleCellule);
        } else { 
            gc.setFill(Color.GOLD);
            gc.fillRect(posX, posY, tailleCellule, tailleCellule);
        }
    }

    public void dessinerObstacle(GraphicsContext gc, double posX, double posY, double tailleCellule)  {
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
}
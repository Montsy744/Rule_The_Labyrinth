    package fr.univlille.iut.sae.labyrinthe.model;

    import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import fr.univlille.iut.sae.labyrinthe.view.MazeObserver;

/**
 * Représente un labyrinthe composé d'une grille de cellules.
 * <p>
 * Le labyrinthe peut être généré de différentes manières selon le type de génération choisi :
 * <ul>
 *     <li>{@link GenerationType#RANDOM} : génération aléatoire simple avec un pourcentage de murs défini.</li>
 *     <li>{@link GenerationType#PATH_MERGING} : génération par fusion de chemins garantissant la connectivité.</li>
 *     <li>{@link GenerationType#NOGENERATION} : aucune génération, utile pour les tests.</li>
 * </ul>
 * Le labyrinthe contient un joueur, une position de sortie et vérifie toujours la possibilité d’un chemin.
 * </p>
 */
public class Maze implements MazeObservable {

    private List<MazeObserver> observers = new ArrayList<>();

    /** Pourcentage de murs à générer dans le labyrinthe. */
    private int percentWall;

    /** Liste contenant toutes les positions correspondant à des murs (100%). */
    private ArrayList<Position> centPercentWall;

    /** Largeur du labyrinthe (en nombre de cellules). */
    private int width;

    /** Hauteur du labyrinthe (en nombre de cellules). */
    private int height;

    /** Grille représentant le labyrinthe. */
    private Cellule[][] grid;

    /** Indique si un chemin entre l’entrée et la sortie existe. */
    private boolean possible;

    /** Position de la cellule de sortie. */
    private Position endPosition;

    /** Joueur associé au labyrinthe. */
    private Player player;

    /** Type de génération utilisé. */
    private GenerationType generationType;

    /**
     * Constructeur principal permettant de générer un labyrinthe complet selon un type de génération choisi.
     *
     * @param percentWall     Pourcentage de murs à placer.
     * @param width           Largeur du labyrinthe.
     * @param height          Hauteur du labyrinthe.
     * @param player          Joueur associé au labyrinthe.
     * @param type            Type de génération ({@link GenerationType}).
     */
    public Maze(int percentWall, int width, int height, Player player, GenerationType type) {
        this.percentWall = percentWall;
        this.player = player;
        this.generationType = type;
        this.grid = new Cellule[height][width];
        int nb_essai = 0;

        switch (generationType) {
            case RANDOM:
                do {
                    this.width = width + 1;
                    this.height = height + 1;
                    this.grid = MazeGenerator.addWallsAlea(this.width, this.height, this.percentWall);
                    this.player.seDeplacer(1, 1);
                    this.grid[player.getY()][player.getX()] = Cellule.PATH;
                    this.endPosition = new Position(this.width - 2, this.height - 2);
                    this.grid[endPosition.getY()][endPosition.getX()] = Cellule.END;
                    this.possible = estPossible(this);
                    nb_essai++;
                } while (!possible);
                System.out.println("Nombre d'essais pour générer un labyrinthe possible : " + nb_essai);
                break;

            case PATH_MERGING:
                this.width = width * 2 + 1;
                this.height = height * 2 + 1;
                this.player.seDeplacer(1, 1);
                this.endPosition = new Position(this.width - 2, this.height - 2);
                this.grid = MazeGenerator.generateByPathMerging(this.width, this.height);
                this.grid[this.endPosition.getY()][this.endPosition.getX()] = new Cellule(Cellule.END_TYPE);
                this.centPercentWall = MazeGenerator.getAllWalls(this.grid);
                this.grid = MazeGenerator.gerePercentWall(this.grid, this.centPercentWall, this.percentWall);
                break;

            case NOGENERATION:
                break;
        }
    }

    /**
     * Constructeur par défaut : crée un labyrinthe aléatoire ({@link GenerationType#RANDOM}).
     *
     * @param percentWall Pourcentage de murs.
     * @param width       Largeur du labyrinthe.
     * @param height      Hauteur du labyrinthe.
     * @param player      Joueur associé.
     */
    public Maze(int percentWall, int width, int height, Player player) {
        this(percentWall, width, height, player, GenerationType.RANDOM);
    }

    /**
     * Constructeur de labyrinthe sans joueur défini.
     *
     * @param percentWall Pourcentage de murs.
     * @param width       Largeur.
     * @param height      Hauteur.
     * @param type        Type de génération.
     */
    public Maze(int percentWall, int width, int height, GenerationType type) {
        this(percentWall, width, height, new Player("Player"), type);
    }

    /**
     * Constructeur utilisé pour les tests.
     *
     * @param grid Grille prédéfinie.
     * @param p    Joueur associé.
     */
    public Maze(Cellule[][] grid, Player p) {
        this(0, grid[0].length, grid.length, p, GenerationType.NOGENERATION);
    }

    /**
     * Constructeur à partir d’un objet {@link Step}.
     *
     * @param step   Étape contenant les paramètres de génération.
     * @param player Joueur associé.
     * @param type   Type de génération.
     */
    public Maze(Step step, Player player, GenerationType type) {
        this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, type);
    }

    /**
     * Constructeur à partir d’un objet {@link Step} avec génération aléatoire.
     *
     * @param step   Étape du mode progression.
     * @param player Joueur associé.
     */
    public Maze(Step step, Player player) {
        this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, GenerationType.RANDOM);
    }

    /** @return le joueur associé au labyrinthe */
    public Player getPlayer() {
        return player;
    }

    /** @return la largeur du labyrinthe */
    public int getWidth() {
        return width;
    }

    /** @return la hauteur du labyrinthe */
    public int getHeight() {
        return height;
    }

    /** @return la grille représentant le labyrinthe */
    public Cellule[][] getGrid() {
        return grid;
    }

    @Override
    public void addObserver(MazeObserver observer) {
        observers.add(observer);
    }

    @Override    
    public void removeObserver(MazeObserver observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notifyObservers() {
        for (MazeObserver observer : observers) {
            observer.update();
        }
    }

    /**
     * Retourne une représentation textuelle du labyrinthe en console.
     * <p>
     * Utilisé principalement pour les tests unitaires et le débogage.
     * </p>
     *
     * @return une chaîne représentant le labyrinthe.
     */
    @Override
    public String toString() {
        String display = "";

        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                if (this.player.getX() == j && this.player.getY() == i)
                    display = display + "🚶 ";
                else if (this.grid[i][j].getType().equals(Cellule.PATH_TYPE))
                    display = display + "   ";
                else if (this.grid[i][j].getType().equals(Cellule.WALL_TYPE))
                    display = display + "■  ";
                else if (this.grid[i][j].getType().equals(Cellule.END_TYPE))
                    display = display + "🏁  ";
                else
                    display = display + "P ";
            }
            display = display + "\n";
        }
        return display;
    }

    /**
     * Vérifie si un labyrinthe est résolvable, c’est-à-dire s’il existe un chemin
     * entre la position du joueur et la sortie.
     *
     * @param lab Le labyrinthe à tester.
     * @return {@code true} si un chemin existe, {@code false} sinon.
     */
    public static boolean estPossible(Maze lab) {
        Stack<Position> pile = new Stack<>();
        Position p = new Position(lab.player.getX(), lab.player.getY());
        ArrayList<Position> dejavu = new ArrayList<>();
        pile.push(p);
        dejavu.add(p);
        ArrayList<Position> voisins = new ArrayList<>();

        while (!pile.isEmpty()) {
            p = pile.peek();
            if (lab.grid[p.getY()][p.getX()].getType().equals(Cellule.END_TYPE)) {
                return true;
            }

            boolean nouveauVoisin = false;
            voisins.clear();
            voisins.add(new Position(p.getX() - 1, p.getY()));
            voisins.add(new Position(p.getX() + 1, p.getY()));
            voisins.add(new Position(p.getX(), p.getY() - 1));
            voisins.add(new Position(p.getX(), p.getY() + 1));

            for (Position v : voisins) {
                int x = v.getX();
                int y = v.getY();
                if (x >= 0 && x < lab.width &&
                        y >= 0 && y < lab.height &&
                        !lab.grid[y][x].getType().equals(Cellule.WALL_TYPE) &&
                        !dejavu.contains(v)) {
                    pile.push(v);
                    dejavu.add(v);
                    nouveauVoisin = true;
                }
            }

            if (!nouveauVoisin) {
                pile.pop();
            }
        }
        return false;
    }

    /**
     * Méthode de test principale affichant différents labyrinthes
     * selon le mode de génération et la difficulté.
     *
     * @param args arguments de ligne de commande (non utilisés)
     */
        public static void main(String[] args) {

            System.out.println("===========================Génération aléatoire===========================");
            Player p = new Player("Bob");
            Maze lab = new Maze(Step.STEP1_EASY, p);
            System.out.println(lab);
            lab = new Maze(Step.STEP1_MEDIUM, p);
            System.out.println(lab);

            lab = new Maze(Step.STEP1_HARD, p);
            System.out.println(lab);

            System.out.println("===========================Génération par fusion de chemins===========================");
            Player p2 = new Player("Hugo");
            System.out.println(p2.getUsername());
            Maze lab2 = new Maze(Step.STEP1_EASY, p2, GenerationType.PATH_MERGING);
            System.out.println(lab2);
            lab2 = new Maze(Step.STEP1_MEDIUM, p2, GenerationType.PATH_MERGING);
            System.out.println(lab2);
            lab2 = new Maze(Step.STEP1_HARD, p2, GenerationType.PATH_MERGING);
            System.out.println(lab2);
        }
    }
    package fr.univlille.iut.sae.labyrinthe.model;

    import java.util.ArrayList;
    import java.util.Stack;


    public class Maze {
        private int percentWall;
        private ArrayList<Position> centPercentWall;
        private int width;
        private int height;
        private Cellule[][] grid;
        private boolean possible;
        private Position endPosition;
        private Player player;
        private GenerationType generationType; // pour pouvoir choisir l'algo de création de lab que l'on veut

        public Maze(int percentWall, int width, int height, Player player, GenerationType type) {
            this.percentWall = percentWall;
            this.player = player;
            this.generationType = type;
            this.grid = new Cellule[height][width];
            int nb_essai = 0;
            // Choisir la méthode de génération
            switch (generationType) {
                // méthode initiale en random
                case RANDOM:
                    do {
                        this.width = width + 1 ; // +2 pour les murs
                        this.height = height + 1;
                        this.grid = MazeGenerator.addWallsAlea(this.width, this.height, this.percentWall);
                        this.player.seDeplacer(1,1);
                        this.grid[player.getY()][player.getX()] = Cellule.PATH;
                        this.endPosition = new Position(this.width - 2,this.height -2);
                        this.grid[endPosition.getY()][endPosition.getX()] = Cellule.END;
                        this.possible = estPossible(this);
                        nb_essai++;
                    } while (!possible);
                    System.out.println("Nombre d'essais pour générer un labyrinthe possible : " + nb_essai);
                    break;
                // méthode de fusion des chemins
                case PATH_MERGING:
                    this.width = width * 2 + 1;
                    this.height = height * 2 + 1;
                    this.player.seDeplacer(1,1);
                    this.endPosition = new Position(this.width - 2,this.height -2);
                    this.grid = MazeGenerator.generateByPathMerging(this.width, this.height);
                    this.grid[this.endPosition.getY()][this.endPosition.getX()] = new Cellule(Cellule.END_TYPE);
                    this.centPercentWall = MazeGenerator.getAllWalls(this.grid);
                    this.grid = MazeGenerator.gerePercentWall(this.grid, this.centPercentWall, this.percentWall);
                    break;

                // aucune génération.
                case NOGENERATION:
                    break;
            }
        }

        // Constructeur par défaut avec génération aléatoire
        public Maze(int percentWall, int width, int height, Player player) {
            this(percentWall, width, height, player, GenerationType.RANDOM);
        }

        public Maze(int percentWall, int width, int height, GenerationType type) {
            this(percentWall, width, height, new Player("Player"), type);
        }


        //pour les tests
        public Maze(Cellule[][] grid, Player p) {
            this(0,grid[0].length, grid.length, p, GenerationType.NOGENERATION);
        }


        public Maze(Step step, Player player, GenerationType type) {
            this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, type);
        }

        public Maze(Step step, Player player) {
            this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, GenerationType.RANDOM);
        }

        public Player getPlayer() {
            return player;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public Cellule[][] getGrid() {
            return grid;
        }

        //Utile notament pour tester les labyrinthes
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
                        display = display + "P "; // P pour problème

                }
                display = display + "\n";
            }
            return display;
        }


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
                    pile.pop(); //
                }
            }
            return false;
        }

        // Méthode main pour tester la classe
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
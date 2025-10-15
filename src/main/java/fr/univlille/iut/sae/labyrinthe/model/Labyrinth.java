    package fr.univlille.iut.sae.labyrinthe.model;

    import java.util.ArrayList;
    import java.util.Random;
    import java.util.Stack;


    public class Labyrinth {
        private int percentWall;
        private int width;
        private int height;
        private Cellule[][] grid;
        private boolean possible;
        private Position endPosition;
        private Player player;
        private GenerationType generationType; // pour pouvoir choisir l'algo de création de lab que l'on veut

        public Labyrinth(int percentWall, int width, int height, Player player, GenerationType type) {
            this.percentWall = percentWall;
            this.width = width;
            this.height = height;
            this.player = player;
            this.generationType = type;
            this.grid = new Cellule[height][width];
            this.endPosition = new Position(width - 1, height - 1);
            // Possibilité de rendre la position de la fin random
            int nb_essai = 0;
            // Choisir la méthode de génération
            switch (generationType) {
                // méthode initiale en random
                case RANDOM:
                    do {
                        this.grid = MazeGenerator.addWallsAlea(this.width, this.height, this.percentWall);
                        this.grid[player.getY()][player.getX()] = Cellule.PATH;
                        this.grid[endPosition.getY()][endPosition.getX()] = Cellule.END;
                        this.possible = this.estPossible();
                        nb_essai++;
                    } while (!possible);
                    System.out.println("Nombre d'essais pour générer un labyrinthe possible : " + nb_essai);
                    break;
                // méthode de fusion des chemins
                case PATH_MERGING:
                    this.grid = MazeGenerator.generateByPathMerging(this.width, this.height);
                    break;
            }
        }

        // Constructeur par défaut avec génération aléatoire
        public Labyrinth(int percentWall, int width, int height, Player player) {
            this(percentWall, width, height, player, GenerationType.RANDOM);
        }

        public Player getPlayer() {
            return player;
        }

        public Labyrinth(Step step, Player player, GenerationType type) {
            this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, type);
        }

        public Labyrinth(Step step, Player player) {
            this(step.getPercentWall(), step.getWidth(), step.getHeight(), player, GenerationType.RANDOM);
        }

        public String toString() {
            String display = "";

            for (int i = 0; i < this.height; i++) {
                for (int j = 0; j < this.width; j++) {
                    if (this.player.getX() == j && this.player.getY() == i)
                        display = display + "🚶 ";
                    else if (this.grid[i][j] == Cellule.PATH)
                        display = display + "□  ";
                    else if (this.grid[i][j] == Cellule.WALL)
                        display = display + "■  ";
                    else if (this.grid[i][j] == Cellule.END)
                        display = display + "🏁  ";
                    else
                        display = display + "P "; // P pour problème

                }
                display = display + "\n";
            }
            return display;
        }

        private boolean estPossible() {
            Stack<Position> pile = new Stack<>();
            Position p = new Position(player.getX(), player.getY());
            ArrayList<Position> dejavu = new ArrayList<>();
            pile.push(p);
            dejavu.add(p);
            ArrayList<Position> voisins = new ArrayList<>();

            while (!pile.isEmpty()) {
                p = pile.peek();
                if (this.grid[p.getY()][p.getX()] == Cellule.END) {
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
                    if (x >= 0 && x < this.width &&
                            y >= 0 && y < this.height &&
                            this.grid[y][x] != Cellule.WALL &&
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

        // pour les tests d'affichage
        public static void main(String[] args) {

            System.out.println("===========================Génération aléatoire===========================");
            Player p = new Player("Bob");
            Labyrinth lab = new Labyrinth(Step.STEP1_EASY, p);
            System.out.println(lab);
            lab = new Labyrinth(Step.STEP1_MEDIUM, p);
            System.out.println(lab);

            lab = new Labyrinth(Step.STEP1_HARD, p);
            System.out.println(lab);

            System.out.println("===========================Génération par fusion de chemins===========================");
            Player p2 = new Player("Hugo");
            System.out.println(p2.getUsername());
            Labyrinth lab2 = new Labyrinth(Step.STEP1_EASY, p2, GenerationType.PATH_MERGING);
            System.out.println(lab2);
            lab2 = new Labyrinth(Step.STEP1_MEDIUM, p2, GenerationType.PATH_MERGING);
            System.out.println(lab2);
            lab2 = new Labyrinth(Step.STEP1_HARD, p2, GenerationType.PATH_MERGING);
            System.out.println(lab2);
        }
    }
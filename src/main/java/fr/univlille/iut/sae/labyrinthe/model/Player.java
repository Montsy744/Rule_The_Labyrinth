package fr.univlille.iut.sae.labyrinthe.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.Item;
import fr.univlille.iut.sae.labyrinthe.model.item_obstacle.ItemType;

/**
 * Représente un joueur dans le jeu du labyrinthe.
 * <p>
 * Chaque joueur possède un nom d'utilisateur, une position dans le labyrinthe,
 * une progression, ainsi qu’un historique des étapes franchies.
 * </p>
 */
public class Player implements Serializable{
    private static final long serialVersionUID = 1L; // version fixe pour sérialisation

    private String username;
    private Position pos;
    private Progress prog;
    private HashMap<Step,Boolean> historique;
    private String characterImage;
    private Set<ItemType> inventory;
    private int score;

    private transient Maze maze; // Référence au labyrinthe (non sauvegardée)

    /**
     * Crée un joueur avec un nom d'utilisateur donné.
     * <p>
     * La position initiale est fixée à (0, 0) et l’historique est vide.
     * </p>
     *
     * @param username le nom du joueur
     */
    public Player(String username) {
        this.username = username;
        this.pos = new Position(0, 0);
        this.historique = new HashMap<>();
        this.inventory = new HashSet<>();
        this.score = 0;
    }

    /**
     * Retourne le nom d'utilisateur du joueur.
     *
     * @return le nom du joueur
     */
    public String getUsername() {return this.username;}

    /**
     * Retourne la coordonnée X actuelle du joueur.
     *
     * @return position X
     */
    public int getX() {return this.pos.getX();}

    /**
     * Retourne la coordonnée Y actuelle du joueur.
     *
     * @return position Y
     */
    public int getY() {return this.pos.getY();}

    /**
     * Retourne la position actuelle du joueur.
     *
     * @return objet Position
     */
    public Position getPos() {return pos;}

    /**
     * Retourne la progression du joueur.
     *
     * @return objet Progress
     */
    public Progress getProg() {return prog;}

    /**
     * Retourne le score du joueur.
     *
     * @return le score en int
     */
    public int getScore() {return score;}

    /**
     * Associe un labyrinthe au joueur.
     * <p>
     * Nécessaire pour notifier les observateurs lorsque le joueur se déplace.
     * </p>
     *
     * @param maze le labyrinthe à associer
     */
    public void setMaze(Maze maze) {
        this.maze = maze;
    }

    /**
     * Remplace le score du joueur
     *
     * @param i le score à mettre
     */
    public void setScore(int i) {
        this.score = i;
    }

    /**
     * Ajoute une valeur au score actuel
     *
     * @param delta la valeur à ajouter (peut être négative)
     */
    public void addScore(int delta) {
        this.score += delta;
    }

    /**
     * Met à jour le score du joueur en recalculant à partir de l'historique des étapes.
     * Règle : chaque niveau complété rapporte un montant fixe selon la difficulté :
     * EASY -> 1000, MEDIUM -> 1250, HARD -> 1500 (indépendamment du numéro de Step)
     */
    public void updateScoreFromHistorique() {
        int total = 0;
        if (this.historique != null) {
            for (Map.Entry<Step, Boolean> e : this.historique.entrySet()) {
                if (Boolean.TRUE.equals(e.getValue()) && e.getKey() != null) {
                    Step s = e.getKey();
                    int diff = s.getDiff();
                    int value;
                    if (diff <= 1) value = 1000;
                    else if (diff == 2) value = 1250;
                    else value = 1500;
                    total += value;
                }
            }
        }
        this.score = total;
    }

    /**
     * Permert de donner une nouvelle position au joueur
     * 
     * @param x position en x
     * @param y position en y
     */
    public void seDeplacer(int x, int y) {
        this.getPos().setX(x);
        this.getPos().setY(y);
        
        // S'assurer que le maze est bien défini
        if (maze == null) {
            throw new IllegalStateException("Le joueur doit être associé à un labyrinthe avant de se déplacer!");
        }
        
        maze.notifyObservers();
    }

    /**
     * Retourne l'historique des étapes franchies par le joueur.
     *
     * @return HashMap contenant les étapes et leur état (gagné ou non)
     */
    public HashMap<Step, Boolean> getHistorique() {
        return historique;
    }

    /**
     * Donne l'étape la plus avancé auquel le joueur a jouer et gagné
     * 
     * @return Step
     */
    public Step getMaxEtape() {
        Step maxStep = Step.STEP1_EASY;
        if (this.getHistorique().isEmpty()) return maxStep;
        for (Step key : this.getHistorique().keySet()) {
            if (key.getStep() > maxStep.getStep()) {
                maxStep = key;
            } else if (key.getStep() == maxStep.getStep() && key.getDiff() > maxStep.getDiff()){
                maxStep = key;
            }
        }
        return maxStep;
    }

    /**
     * Définit l'historique des étapes du joueur.
     * <p>
     * Accepte null (normalisé en HashMap vide) et effectue une copie défensive si nécessaire.
     * </p>
     *
     * @param historique Map des étapes et leur état
     */
    public void setHistorique(Map<Step, Boolean> historique) {
        // on accepte null, et on normalise en HashMap vide
        if (historique == null) {
            this.historique = new HashMap<>();
        } else if (historique instanceof HashMap) {
            this.historique = (HashMap<Step, Boolean>) historique;
        } else {
            this.historique = new HashMap<>(historique); // copie défensive
        }
        updateScoreFromHistorique();
    }

    /**
     * Retourne le chemin de l'image associée au personnage.
     */
    public String getCharacterImage() {
        return characterImage;
    }

    /**
     * Définit le chemin de l'image associée au personnage.
     *
     * @param characterImage le chemin de la nouvelle image du personnage
     */
    public void setCharacterImage(String characterImage) {
        this.characterImage = characterImage;
    }

    /**
     * Ajoute un objet à l’inventaire du joueur.
     * L’item est marqué comme collecté et son type est stocké.
     *
     * @param item l’item à récupérer
     */
    public void collectItem(Item item) {
        inventory.add(item.getType());
        item.setCollected(true);
        System.out.println("Item collecté : " + item.getType().getName());
    }

    /**
     * Vérifie si un type d’item est présent dans l’inventaire.
     *
     * @param type le type d’item recherché
     * @return true si l’inventaire contient ce type, false sinon
     */
    public boolean hasItem(ItemType type) {
        return inventory.contains(type);
    }

    /**
     * Retourne une copie de l’inventaire du joueur.
     * Permet d’éviter la modification directe de l’inventaire interne.
     *
     * @return un ensemble contenant les types d’items collectés
     */
    public Set<ItemType> getInventory() {
        return new HashSet<>(inventory);
    }

    /**
     * Marque une étape comme complétée.
     *
     * @param step l'étape à marquer comme complétée
     */
    public void completeStep(Step step) {
        if (step != null) {
            if (historique == null) {
                historique = new HashMap<>();
            }
            historique.put(step, true);
            // mettre à jour le score après avoir complété une étape
            updateScoreFromHistorique();
        }
    }
}

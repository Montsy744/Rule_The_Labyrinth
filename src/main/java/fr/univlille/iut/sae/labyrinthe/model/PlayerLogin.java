package fr.univlille.iut.sae.labyrinthe.model;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestionnaire de joueurs avec instance unique.
 * <p>
 * Cette classe permet de sauvegarder et charger des joueurs depuis un fichier local.
 * Elle fournit des méthodes pour vérifier l’existence d’un pseudo, ajouter un joueur,
 * récupérer un joueur et mettre à jour les informations d’un joueur.
 * L’instance unique assure qu’il n’existe qu’une seule gestion centralisée des joueurs.
 * </p>
 */
public class PlayerLogin {

    private static final String DATA_FILENAME = "players.dat";
    private static PlayerLogin instance;

    private final Path dataFile;
    private Map<String, Player> players;

    /**
     * Constructeur privé pour l’instance unique.
     * <p>
     * Initialise la structure interne et charge les joueurs depuis le fichier.
     * </p>
     */
    private PlayerLogin() {
        this.dataFile = Path.of(System.getProperty("user.dir")).resolve(DATA_FILENAME);
        this.players = new HashMap<>();
        loadFromFile();
    }

    /**
     * Retourne l'instance unique de {@link PlayerLogin}.
     *
     * @return l'instance unique
     */
    public static PlayerLogin getInstance() {
        if (instance == null) instance = new PlayerLogin();
        return instance;
    }

    /**
     * Charge les joueurs depuis le fichier de données.
     * <p>
     * Si le fichier n’existe pas, la liste des joueurs est initialisée vide.
     * </p>
     */
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        if (Files.notExists(dataFile)) {
            players = new HashMap<>();
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(
                Files.newInputStream(dataFile)))) {
            Object obj = ois.readObject();
            if (obj instanceof HashMap) {
                players = (HashMap<String, Player>) obj;
            } else {
                players = new HashMap<>();
            }
        } catch (Exception e) {
            e.printStackTrace();
            players = new HashMap<>();
        }
    }

    /**
     * Sauvegarde la liste des joueurs dans le fichier de données.
     * <p>
     * Cette opération écrase le fichier existant avec les données actuelles.
     * </p>
     */
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(
                Files.newOutputStream(dataFile)))) {
            oos.writeObject(players);
            oos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Vérifie si un pseudo existe déjà dans la base de joueurs.
     *
     * @param username le pseudo à vérifier
     * @return {@code true} si le pseudo existe, {@code false} sinon
     */
    public boolean usernameExists(String username) {
        return players.containsKey(username);
    }

    /**
     * Ajoute un nouveau joueur.
     * <p>
     * Si le pseudo est vide ou déjà existant, l’ajout échoue.
     * </p>
     *
     * @param player le joueur à ajouter
     * @return {@code true} si le joueur a été ajouté, {@code false} sinon
     */
    public boolean addPlayer(Player player) {
        String username = player.getUsername();
        if (username == null || username.isBlank()) return false;
        if (players.containsKey(username)) return false;
        players.put(username, player);
        saveToFile();
        return true;
    }

    /**
     * Récupère un joueur à partir de son pseudo.
     *
     * @param username le pseudo du joueur
     * @return le joueur correspondant, ou {@code null} si inexistant
     */
    public Player getPlayer(String username) {
        return players.get(username);
    }

    /**
     * Met à jour les informations d’un joueur existant.
     * <p>
     * Si le joueur est nul ou que son pseudo est nul, l’opération est ignorée.
     * </p>
     *
     * @param player le joueur à mettre à jour
     */
    public void updatePlayer(Player player) {
        if (player == null || player.getUsername() == null) return;
        players.put(player.getUsername(), player);
        saveToFile();
    }
}

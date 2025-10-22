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
 * Gestionnaire simple pour sauvegarder / charger les joueurs.
 * Implémentation singleton.
 */
public class PlayerLogin {

    private static final String DATA_FILENAME = "players.dat";
    private static PlayerLogin instance;

    private final Path dataFile;
    private Map<String, Player> players;

    private PlayerLogin() {
        this.dataFile = Path.of(System.getProperty("user.dir")).resolve(DATA_FILENAME);
        this.players = new HashMap<>();
        loadFromFile();
    }

    public static PlayerLogin getInstance() {
        if (instance == null) instance = new PlayerLogin();
        return instance;
    }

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

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(
                Files.newOutputStream(dataFile)))) {
            oos.writeObject(players);
            oos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean usernameExists(String username) {
        return players.containsKey(username);
    }

    public boolean addPlayer(Player player) {
        String username = player.getUsername();
        if (username == null || username.isBlank()) return false;
        if (players.containsKey(username)) return false;
        players.put(username, player);
        saveToFile();
        return true;
    }

    public Player getPlayer(String username) {
        return players.get(username);
    }

    public void updatePlayer(Player player) {
        if (player == null || player.getUsername() == null) return;
        players.put(player.getUsername(), player);
        saveToFile();
    }
}

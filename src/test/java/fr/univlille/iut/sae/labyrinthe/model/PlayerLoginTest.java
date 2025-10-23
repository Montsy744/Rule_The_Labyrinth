package fr.univlille.iut.sae.labyrinthe.model;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerLoginTest {

    private PlayerLogin playerLogin;
    private Path dataFile;

    @BeforeEach
    void setUp() {
        playerLogin = PlayerLogin.getInstance();
        dataFile = Path.of(System.getProperty("user.dir")).resolve("players.dat");
        if (Files.exists(dataFile)) {
            try {
                Files.delete(dataFile);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @AfterEach
    void tearDown() {
        if (Files.exists(dataFile)) {
            try {
                Files.delete(dataFile);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Test
    void testAddPlayerWithExistingUsername() {
        Player player1 = new Player("testUser");
        Player player2 = new Player("testUser");
        playerLogin.addPlayer(player1);
        assertFalse(playerLogin.addPlayer(player2));
    }

    @Test
    void testAddPlayerWithInvalidUsername() {
        Player player = new Player("");
        assertFalse(playerLogin.addPlayer(player));
    }

    @Test
    void testUpdatePlayer() {
        Player player = new Player("testUser");
        playerLogin.addPlayer(player);
        playerLogin.updatePlayer(player);
        assertNotNull(playerLogin.getPlayer("testUser"));
    }
}
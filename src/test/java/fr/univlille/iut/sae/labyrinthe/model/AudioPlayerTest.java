package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

class AudioPlayerTest {

    @Test
    public void test_audio_player_initialization() {
        AudioPlayer audioPlayer = new AudioPlayer();
        assertNotNull(audioPlayer);
    }

    @Test
    public void test_play_stop_audio() {
        AudioPlayer audioPlayer = new AudioPlayer();
        assertDoesNotThrow(() -> audioPlayer.stopAndPlay("Fact1.mp3"));
        try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        assertDoesNotThrow(() -> audioPlayer.stop());
    }

    @Test
    public void test_play_audio_multiple_times() {
        AudioPlayer audioPlayer = new AudioPlayer();

        assertDoesNotThrow(() -> {
            audioPlayer.stopAndPlay("Fact1.mp3");
            try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            audioPlayer.stopAndPlay("Fact1.mp3");
            try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            audioPlayer.stop();
        });
    }

    @Test
    public void test_play_random_fact() {
        AudioPlayer player = new AudioPlayer();
        assertDoesNotThrow(() -> player.playRandomFact());
        try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        assertDoesNotThrow(() -> player.stop());
    }

    @Test
    public void test_loop() {
        AudioPlayer player = new AudioPlayer();
        assertDoesNotThrow(() -> player.loop("/fr/univlille/iut/sae/labyrinthe/audio/facts/Fact1.mp3"));
        try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        assertDoesNotThrow(() -> player.stop());
    }
}
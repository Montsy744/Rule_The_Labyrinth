package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.*;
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
}
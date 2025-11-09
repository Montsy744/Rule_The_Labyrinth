package fr.univlille.iut.sae.labyrinthe.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class AudioPlayerTest {

    @Test
    public void test_audio_player_initialization() {
        AudioPlayer audioPlayer = new AudioPlayer("src\\test\\java\\fr\\univlille\\iut\\sae\\labyrinthe\\ressources\\audio\\Fact1.mp3");
        assertFalse(audioPlayer.isPlaying()); 
    }

    @Test
    public void test_play_audio() {
        AudioPlayer audioPlayer = new AudioPlayer("src\\test\\java\\fr\\univlille\\iut\\sae\\labyrinthe\\ressources\\audio\\Fact1.mp3");

        audioPlayer.play();
        assertTrue(audioPlayer.isPlaying()); 

        
        audioPlayer.stop();
        assertFalse(audioPlayer.isPlaying()); 
    }

    @Test
    public void test_stop_audio() {
        AudioPlayer audioPlayer = new AudioPlayer("src\\test\\java\\fr\\univlille\\iut\\sae\\labyrinthe\\ressources\\audio\\Fact1.mp3");

        
        audioPlayer.play();
        assertTrue(audioPlayer.isPlaying()); 

        
        audioPlayer.stop();
        assertFalse(audioPlayer.isPlaying()); 
    }

    @Test
    public void test_play_audio_multiple_times() {
        AudioPlayer audioPlayer = new AudioPlayer("src\\test\\java\\fr\\univlille\\iut\\sae\\labyrinthe\\ressources\\audio\\Fact1.mp3");

        
        audioPlayer.play();
        assertTrue(audioPlayer.isPlaying()); 

        
        audioPlayer.play();
        assertTrue(audioPlayer.isPlaying()); 
    }
}
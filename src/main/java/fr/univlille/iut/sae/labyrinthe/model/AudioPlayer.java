package fr.univlille.iut.sae.labyrinthe.model;

import javazoom.jl.player.Player;
import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class AudioPlayer {

    private Player player;
    private Thread playbackThread;
    private boolean looping = false;

    public void play(String filePath) {
        stop(); // Arrête un éventuel son déjà en cours

        if(!isPath(filePath)){
            filePath = "/fr/univlille/iut/sae/labyrinthe/audio/" + filePath;
        }

        String pathToUse = filePath; // Il faut une variable non modifiée pour la lambda en dessous

        playbackThread = new Thread(() -> {
            try {
                FileInputStream fis = new FileInputStream(pathToUse);
                BufferedInputStream bis = new BufferedInputStream(fis);
                player = new Player(bis);

                player.play();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        playbackThread.start();
    }

    public void loop(String filePath) {
        stop();
        looping = true;

        playbackThread = new Thread(() -> {
            try {
                while (looping) {
                    FileInputStream fis = new FileInputStream(filePath);
                    BufferedInputStream bis = new BufferedInputStream(fis);
                    player = new Player(bis);
                    player.play();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        playbackThread.start();
    }

    public void stop() {
        looping = false;
        if (player != null) {
            player.close();
        }
        if (playbackThread != null) {
            playbackThread.interrupt();
        }
    }

    private boolean isPath(String filename){
        return filename.contains("/");
    }
}

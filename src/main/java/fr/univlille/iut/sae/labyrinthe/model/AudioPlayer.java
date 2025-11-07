package fr.univlille.iut.sae.labyrinthe.model;

import javazoom.jl.player.Player; 
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.File;

/**
 * Classe permettant de lire un fichier MP3 en utilisant JLayer
 */
public class AudioPlayer {
    
    private Player player;
    private File audioFile;
    private boolean isPlaying = false;

    /**
     * Constructeur. Charge le chemin du fichier audio.
     * @param filePath Le chemin d'accès au fichier MP3.
     */
    public AudioPlayer(String filePath) {
        this.audioFile = new File(filePath);
    }

    /**
     * Démarre la lecture du fichier MP3 dans un nouveau thread.
     */
    public void play() {
        if (isPlaying) {
            return; // pas lire plusieurs audios à la fois
        }

        try {
            // Création des flux d'entrée.
            FileInputStream fis = new FileInputStream(audioFile);
            BufferedInputStream bis = new BufferedInputStream(fis);
            
            this.player = new Player(bis);
            isPlaying = true;

            // Démarrage de la lecture dans un Thread séparé.
            // (pour être capable de toujours bouger)
            Thread lectureThread = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        player.play();
                    } catch (Exception e) {
                        System.err.println("Erreur lors de la lecture du MP3 : " + e.getMessage());
                    } finally {
                        isPlaying = false; // se ferme à la fin de la lecture 
                    }
                }
            });
            lectureThread.start();

        } catch (Exception e) {
            System.err.println("Erreur lors du chargement ou de l'initialisation du MP3 : " + e.getMessage());
        }
    }

    /**
     * Arrête la lecture du fichier MP3.
     */
    public void stop() {
        if (player != null && isPlaying) {
            player.close();
            isPlaying = false;
        }
    }
    
    /**
     * Vérifie si un son est en cours de lecture.
     * @return true si le son est en cours, false sinon.
     */
    public boolean isPlaying() {
        return isPlaying;
    }
}
package fr.univlille.iut.sae.labyrinthe.model;

import javazoom.jl.player.Player;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Random;

/**
 * Classe permettant de lire des fichiers audio au format MP3.
 * Elle offre des fonctionnalités pour jouer un fichier une seule fois
 * ou en boucle, ainsi que pour arrêter la lecture en cours.
 */
public class AudioPlayer {

    private Player player;
    private Thread playbackThread;
    private boolean looping = false;

    /**
     * Lit un fichier MP3 une seule fois de manière non bloquante.
     * Si le chemin fourni n'est pas complet, le chemin par défaut
     * "/fr/univlille/iut/sae/labyrinthe/audio/" est utilisé.
     *
     * @param filePath Le chemin du fichier MP3 à lire.
     */
    public void play(String filePath) {
        stop(); // Arrête un éventuel son déjà en cours

        if(!isPath(filePath)){
            filePath = "/fr/univlille/iut/sae/labyrinthe/audio/facts/" + filePath;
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

    /**
     * Lit un fichier MP3 en boucle jusqu'à l'appel de {@link #stop()}.
     *
     * @param filePath Le chemin du fichier MP3 à lire en boucle.
     */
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

    /**
     * Arrête la lecture en cours, que ce soit une lecture unique ou en boucle.
     * Ferme le lecteur audio et interrompt le thread de lecture si nécessaire.
     */
    public void stop() {
        looping = false;
        if (player != null) {
            player.close();
        }
        if (playbackThread != null) {
            playbackThread.interrupt();
        }
    }

    /**
     * Vérifie si le nom de fichier fourni contient un chemin.
     *
     * @param filename Le nom du fichier à vérifier.
     * @return true si le nom contient un séparateur de chemin "/", false sinon.
     */
    private boolean isPath(String filename){
        return filename.contains("/");
    }

    /**
     * Joue aléatoirement un des fichiers "FactX.mp3" présents dans le dossier
     * "/fr/univlille/iut/sae/labyrinthe/audio/facts".
     */
    public void playRandomFact() {
        Random random = new Random();

        ArrayList<String> randomFactFiles = new ArrayList<>();
        for(int i = 1; i <= getNbFacts(); i++ ){
            randomFactFiles.add("Fact" + i + ".mp3");
        }

        play(randomFactFiles.get(random.nextInt(randomFactFiles.size())));
    }
    
    /**
     * Compte le nombre de fichiers présents dans le dossier
     * "/fr/univlille/iut/sae/labyrinthe/audio/facts".
     *
     * @return Le nombre total de fichiers dans le dossier.
     */
    private int getNbFacts(){
        int nbFacts = 0;
        File folder = new File("/fr/univlille/iut/sae/labyrinthe/audio/facts");

        if (!folder.isDirectory()) {
            return nbFacts;
        }
       
        // Récupère tous les fichiers (et dossiers) dans le dossier
        File[] files = folder.listFiles();
        
        for (File f : files) {
            if (f.isFile()) {  // On vérifie que ce n'est pas un dossier
                nbFacts++;
            }
        }
        return nbFacts;
    }
}

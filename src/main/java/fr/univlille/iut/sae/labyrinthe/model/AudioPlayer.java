package fr.univlille.iut.sae.labyrinthe.model;

import javazoom.jl.player.Player;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Random;
import java.util.stream.Stream;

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
     * Le chemin complet n'est pas nécessaire
     *
     * @param filePath Le chemin du fichier MP3 à lire.
     */
    public void play(String filePath) {
        String finalPath; // Obligé sinon problème avec la lambda
        if (!isPath(filePath)) {
            if(isFact(filePath)){
                finalPath = "/fr/univlille/iut/sae/labyrinthe/audio/facts/" + filePath;
            } else {
                finalPath = "/fr/univlille/iut/sae/labyrinthe/audio/bruit/" + filePath;
            }
            
        } else {
            finalPath = filePath;
        }

        playbackThread = new Thread(() -> {
            try {
                java.io.InputStream is = getClass().getResourceAsStream(finalPath);
                BufferedInputStream bis = new BufferedInputStream(is);
                player = new Player(bis);
                player.play();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        playbackThread.start();
    }

    /**
     *  Arrête le fichier en train d'être lu (s'il y en a un) 
     *  Lit ensuite un fichier MP3 une seule fois de manière non bloquante.
     *
     * (Le chemin complet n'est pas nécessaire)
     *
     * @param filePath Le chemin du fichier MP3 à lire.
     */
    public void stopAndPlay(String filePath) {
        stop(); 
        play(filePath);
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
                    java.io.InputStream is = getClass().getResourceAsStream(filePath);
                    BufferedInputStream bis = new BufferedInputStream(is);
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

        stopAndPlay(randomFactFiles.get(random.nextInt(randomFactFiles.size())));
    }

    /**
     * Compte le nombre de fichiers présents dans le dossier
     * "/fr/univlille/iut/sae/labyrinthe/audio/facts".
     *
     * @return Le nombre total de fichiers dans le dossier.
     */
    private int getNbFacts() {

        java.net.URL url = getClass().getResource("/fr/univlille/iut/sae/labyrinthe/audio/facts");

        Path folder;
        try {
            folder = Paths.get(url.toURI());
        } catch (URISyntaxException e) {
            System.out.println("Erreur get Nb facts" + e.getMessage());
            return 0;
        }
        
        if (!Files.isDirectory(folder)) return 0;

        try (Stream<Path> files = Files.list(folder)) {
            return (int) files.filter(Files::isRegularFile).count();
        } catch (IOException e) {
            System.out.println("Erreur pour obtenir le nombre de facts : " + e.getMessage());
            return 0;
        }
    }

    private boolean isFact(String file){
        return file.contains("Fact");
    }
}

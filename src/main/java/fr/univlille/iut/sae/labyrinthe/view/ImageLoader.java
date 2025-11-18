package fr.univlille.iut.sae.labyrinthe.view;

import javafx.scene.image.Image;

/**
 * Classe responsable du chargement des images utilisées dans la vue.
 * <p>
 * Cette classe permet de récupérer une image à partir d'un nom de fichier ou d'un
 * chemin complet. Si le nom fourni n'est pas un chemin (ne contient pas de "/"),
 * alors il est automatiquement transformé en chemin valide correspondant au
 * dossier des assets du projet.
 * </p>
 */
public class ImageLoader {

    /**
     * Retourne une image correspondant au nom ou au chemin fourni.
     * <p>
     * Si {@code filename} ne contient pas de "/", il est interprété comme un
     * nom de fichier et automatiquement converti en chemin du projet.
     * </p>
     *
     * @param filename nom du fichier ou chemin relatif/absolu
     * @return l'image chargée ; {@code null} si le fichier n'a pas pu être chargé
     */
    public Image getImage(String filename){
        if (!isPath(filename)) {
            filename = changeToFilePath(filename);
        }

        try {
            return new Image(getClass().getResource(filename).toExternalForm());
        } catch (Exception e) {
            return null; // fallback si l'image n'est pas trouvée
        }
    }

    /**
     * Indique si la chaîne correspond à un chemin
     * (présence d'un caractère '/').
     *
     * @param filename chaîne à tester
     * @return {@code true} si la chaîne contient un '/', sinon {@code false}
     */
    private boolean isPath(String filename){
        return filename.contains("/");
    }

    /**
     * Convertit un nom de fichier simple en chemin complet valide vers
     * le dossier des assets du projet.
     *
     * @param filename nom du fichier
     * @return chemin transformé incluant le package des assets
     */
    private String changeToFilePath(String filename){
        return "/fr/univlille/iut/sae/labyrinthe/asset/"
                + ifIsOtherPackageFileChangeFileName(filename);
    }

    /**
     * Ajoute automatiquement un sous-dossier spécifique si le fichier
     * appartient à une catégorie particulière.
     *
     * @param filename nom du fichier
     * @return nom du fichier précédé d'un sous-dossier si nécessaire
     */
    private String ifIsOtherPackageFileChangeFileName(String filename){
        if (filename.contains("player")) {
            return "player/" + filename;
        } else if (filename.contains("door")){
            return "door/" + filename;
        } else if (filename.contains("chest")){
            return "chest/" + filename;
        } else if (filename.contains("obstacle")){
            return "obstacle/" + filename;
        }
        return filename;
    }
}

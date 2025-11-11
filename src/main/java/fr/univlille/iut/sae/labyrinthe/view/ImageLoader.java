package fr.univlille.iut.sae.labyrinthe.view;

import javafx.scene.image.Image;

public class ImageLoader {
    public Image getImage(String filename){
        if(!isPath(filename)){
            filename = changeToFilePath(filename);
        }

        try {
            return new Image(getClass().getResource(filename).toExternalForm());
        } catch (Exception e) {
            return null; // fallback vers couleur si image non trouvée
        }
    }

    private boolean isPath(String filename){
        return filename.contains("/");
    }

    private String changeToFilePath(String filename){
        return "/fr/univlille/iut/sae/labyrinthe/asset/" + ifIsOtherPackageFileChangeFileName(filename);
    }

    private String ifIsOtherPackageFileChangeFileName(String filename){
        if(filename.contains("player")){
            return "player/" + filename;
        }
        return filename;
    }
}
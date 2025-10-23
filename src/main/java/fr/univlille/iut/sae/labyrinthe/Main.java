package fr.univlille.iut.sae.labyrinthe;

import fr.univlille.iut.sae.labyrinthe.view.StartView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setWidth(900);
        primaryStage.setHeight(925);

        new StartView().show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
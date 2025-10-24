package fr.univlille.iut.sae.labyrinthe.model;

import fr.univlille.iut.sae.labyrinthe.view.MazeObserver;

public interface MazeObservable {
    void addObserver(MazeObserver observer);
    void removeObserver(MazeObserver observer);
    void notifyObservers();
}

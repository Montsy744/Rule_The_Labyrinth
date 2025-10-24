package fr.univlille.iut.sae.labyrinthe.observer;

public interface MazeObservable {
    void addObserver(MazeObserver observer);
    void removeObserver(MazeObserver observer);
    void notifyObservers();
}

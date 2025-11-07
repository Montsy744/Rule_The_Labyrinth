package fr.univlille.iut.sae.labyrinthe.model;

import fr.univlille.iut.sae.labyrinthe.view.MazeObserver;

/**
 * Interface représentant un labyrinthe observable.
 * <p>
 * Un labyrinthe implémentant cette interface peut notifier des observateurs
 * (instances de {@link MazeObserver}) lorsque des modifications importantes
 * surviennent, par exemple lorsqu’un joueur se déplace ou qu’une cellule change.
 * </p>
 */
public interface MazeObservable {

    /**
     * Ajoute un observateur au labyrinthe.
     * <p>
     * L'observateur sera notifié lors des changements du labyrinthe via {@link #notifyObservers()}.
     * </p>
     *
     * @param observer l'observateur à ajouter
     */
    void addObserver(MazeObserver observer);

    /**
     * Supprime un observateur du labyrinthe.
     * <p>
     * L'observateur ne sera plus notifié des modifications.
     * </p>
     *
     * @param observer l'observateur à retirer
     */
    void removeObserver(MazeObserver observer);

    /**
     * Notifie tous les observateurs enregistrés d'une modification du labyrinthe.
     * <p>
     * Chaque observateur verra sa méthode {@link MazeObserver#update()} appelée.
     * </p>
     */
    void notifyObservers();
}

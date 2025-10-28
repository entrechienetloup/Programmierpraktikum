package app.exercise.adt;

import java.util.*;

/**
 * Inorder Iterator für den binären Suchbaum.
 * @param <E> Typ der Elemente
 */
public class BSTreeIterator<E extends Comparable<E>> implements Iterator<E> {
    private Stack<BSTree.Node<E>> stapel = new Stack<>();
    private BSTree.Node<E> aktueller;
    // private boolean removeErlaubt = false;

    // Konstruktor, initialisiert Iterator (übergibt die Wurzel)
    BSTreeIterator(BSTree.Node<E> wurzel) {
        aktueller = wurzel;
        // Alle linken Kinder auf Stack bis zum ersten Blatt weil Iterators immer vom ersten Element starten
        while (aktueller != null) {
            stapel.push(aktueller);
            aktueller = aktueller.links;
        }
    }

    @Override
    public boolean hasNext() {
        return !stapel.isEmpty();
    }

    @Override
    public E next() {
        if (!hasNext()) throw new NoSuchElementException();
        BSTree.Node<E> n = stapel.pop();
        E wert = n.wert;
        // Rechten Teilbaum auf Stack pushen (alle linken Nachfolger)
        BSTree.Node<E> temp = n.rechts;
        while (temp != null) {
            stapel.push(temp);
            temp = temp.links;
        }
        // removeErlaubt = true;
        return wert;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
    /*
    Viele Strukturen (wie dein Binärbaum-)Iterator sind nur zum Lesen, nicht zum Löschen gedacht.
    Das implementieren von „löschen während Iteration“ wäre meist komplizierter und fehleranfällig.
    Java möchte aber einheitliche Interfaces (Iterator muss remove haben, egal ob unterstützt oder nicht).
 */
}
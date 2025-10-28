package app.exercise.adt;

import app.exercise.visualtree.DrawableTreeElement;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class BSTree<E extends Comparable<E>> extends AbstractCollection<E> {
    /**
     * Baumknoten. Implementiert DrawableTreeElement für Visualisierung.
     */
    static class Node<E> implements DrawableTreeElement<E> {
        E wert;
        Node<E> links, rechts;

        Node(E w) { wert = w; }

        public DrawableTreeElement<E> getLeft() { return links; }
        public DrawableTreeElement<E> getRight() { return rechts; }
        public boolean isRed() { return false; } // beliebig, da kein Rot-Schwarz!
        public E getValue() { return wert; }
    }

    /** Wurzel des Suchbaums */
    private Node<E> wurzel;
    /** Anzahl der gespeicherten Elemente */
    private int anzahl = 0;

    /** Gibt die Anzahl der Elemente zurück. */
    @Override
    public int size() { return anzahl; }

    /** Prüft, ob ein Wert im Baum enthalten ist. */
    @SuppressWarnings("unchecked")
    @Override
    public boolean contains(Object o) {
        try {
            E suchwert = (E) o;
            Node<E> k = wurzel;
            while (k != null) {
                int cmp = suchwert.compareTo(k.wert);
                if (cmp == 0) return true;
                k = (cmp < 0) ? k.links : k.rechts;
            }
            return false;
        } catch (ClassCastException e) {
            return false;
        }
    }

    @Override
    public boolean add(E e) {
        if (wurzel == null) {
            wurzel = new Node<>(e);
            anzahl++;
            return true;
        }
        Node<E> k = wurzel, vater = null;
        int cmp = 0;
        while (k != null) {
            cmp = e.compareTo(k.wert);
            vater = k;
            if (cmp == 0) return false; // schon drin
            k = (cmp < 0) ? k.links : k.rechts;
        }
        Node<E> neuerKnoten = new Node<>(e);
        if (cmp < 0) vater.links = neuerKnoten;
        else vater.rechts = neuerKnoten;
        anzahl++;
        return true;
    }
    /**
    wurzel zeigt auf die Baumwurzel und bleibt immer ganz oben, der referenziert nicht den aktuellen/unteren Punkt des Baums.
    Am Ende der Schleife ist k == null. Du hast also mit k keinen gültigen Knoten mehr, um dort was anzuhängen.
    Nur vater hat noch einen Bezug: Er zeigt auf den Knoten, dessen Kind gerade null ist.
*/
/**Es wird genau entfernt, indem die Referenz von „oben“ auf „unten“ so umgebogen wird, dass der zu entfernende Knoten aus dem Baum verschwindet.
Das eigentliche „Löschen“ passiert, indem Elternknoten auf das richtige Kind oder auf null gesetzt wird*/
    @SuppressWarnings("unchecked")//sonst Fehler bei E suchwert = (E) o;
    @Override
    public boolean remove(Object o) {
        try {
            E suchwert = (E) o;
            Node<E> k = wurzel, vater = null;
            boolean istLinksKind = false;
            // Suche Knoten
            while (k != null) {
                int cmp = suchwert.compareTo(k.wert);
                if (cmp == 0) break;
                vater = k;
                if (cmp < 0) { istLinksKind = true; k = k.links; }
                else         { istLinksKind = false; k = k.rechts; }
            }
            if (k == null) return false; // nicht gefunden

            // Fall 1/2: mind. ein Kind null
            if (k.links == null || k.rechts == null) {
                Node<E> kind = (k.links != null) ? k.links : k.rechts;
                if (vater == null) wurzel = kind;
                else if (istLinksKind) vater.links = kind;
                else vater.rechts = kind;
            } else {
                // Fall 3: zwei Kinder, ersetze durch den kleinsten Knoten rechts
                Node<E> n = k.rechts, vN = k;
                while (n.links != null) {
                    vN = n; n = n.links;
                }
                k.wert = n.wert;
                // N ist Blatt oder hat rechtes Kind
                if (vN == k) vN.rechts = n.rechts;
                else vN.links = n.rechts;
            }
            anzahl--;
            return true;
        } catch (ClassCastException e) {
            return false;
        }
    }

    // Iterator
    @Override
    public Iterator<E> iterator() {
        return new BSTreeIterator<E>(wurzel);
    }

    /** Gibt die Wurzel zurück (für Visualisierung) */
    public DrawableTreeElement<E> getDrawableRoot() { return wurzel; }

    /** toString - Ausgabe inorder */
    @Override
    public String toString() {// aus AbstractCollection
        StringBuilder sb = new StringBuilder();
        for(E e : this)
            sb.append(e).append(" ");
        return sb.toString();
    }

    /** Entfernt alle weiteren optionalen Operationen */
    @Override// aus AbstractCollection
    public void clear() {
        throw new UnsupportedOperationException();
    }
}
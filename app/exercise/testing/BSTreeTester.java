package app.exercise.testing;

import app.exercise.algebra.CompRational;
import app.exercise.adt.BSTree;
import app.exercise.visualtree.RedBlackTreeDrawer;/**
Im Classpath:
    build/app/exercise/visualtree/RedBlackTreeDrawer.class (aus deinem eigenen Quellcode kompiliert)
oder im Archiv:
    RedBlackTreeDrawer.jar!/app/exercise/visualtree/RedBlackTreeDrawer.class (aus dem JAR)

Mit import app.exercise.visualtree.RedBlackTreeDrawer;
sucht Java im gesamten Classpath:
        erst in Klassenverzeichnissen wie build/,
        dann in jedem JAR-Archiv wie RedBlackTreeDrawer.jar,
        ob es dort diese class-Datei in diesem Unterordner gibt.
**/
import java.util.*;

/**
 * Testklasse für BSTree mit Kommandzeilenargumenten und Visualisierung
 */
public class BSTreeTester {
    public static void main(String[] args) {
        if (args.length == 0 || args.length % 2 != 0) {
            System.err.println("Bitte eine gerade Anzahl Zahlen (Zaehler Nenner) angeben!");
            return;
        }

        // Parsen der rationalen Zahlen
        List<CompRational> zahlen = new ArrayList<>();
        for (int i = 0; i < args.length; i += 2) {
            try {
                long zaehler = Long.parseLong(args[i]);
                long nenner  = Long.parseLong(args[i+1]);
                zahlen.add(new CompRational(zaehler, nenner));
            } catch (NumberFormatException e) {
                System.err.println("Ungültige Eingabe: "+args[i]+" "+args[i+1]);
                return;
            }
        }

        // Hauptbaum
        BSTree<CompRational> primaer = new BSTree<>();
        for (CompRational x : zahlen) primaer.add(x);

        // toArray und Ausgabe, irgendwie immer automatisch nach inorder sortiert
        Object[] feld = primaer.toArray();
        System.out.println("Primaerer Baum (toArray):");
        for(Object o : feld) System.out.println(o);

        // Zwei sekundäre Bäume, alternierend füllen
        BSTree<CompRational> sek1 = new BSTree<>();
        BSTree<CompRational> sek2 = new BSTree<>();
        for (int i = 0; i < zahlen.size(); i++)
            if (i%2==0) sek1.add(zahlen.get(i));
            else sek2.add(zahlen.get(i));

        System.out.println("Sekundaerer Baum 1 (toString): "+sek1);
        System.out.println("Sekundaerer Baum 2 (toString): "+sek2);

        // Iterationen, auch automatisch in Inorder
        System.out.println("Primaer Inorder:");
        for (CompRational r : primaer) System.out.print(r + " ");
        System.out.println("\nSek 1 Inorder:");
        for (CompRational r : sek1) System.out.print(r + " ");
        System.out.println("\nSek 2 Inorder:");
        for (CompRational r : sek2) System.out.print(r + " ");
        System.out.println();

        // containsAll und contains Tests
        System.out.println("sek1 in primaer? "+primaer.containsAll(sek1));
        System.out.println("sek2 in primaer? "+primaer.containsAll(sek2));
        if (!zahlen.isEmpty()) {
            CompRational erstes = zahlen.get(0);
            CompRational letztes = zahlen.get(zahlen.size()-1);
            System.out.println("Enthält erstes? "+primaer.contains(erstes));
            System.out.println("Enthält letztes? "+primaer.contains(letztes));
            // Entferne erstes und letztes
            primaer.remove(erstes);
            primaer.remove(letztes);
            System.out.println("Nach Entfernen erstes+letztes Inorder:");
            for (CompRational r : primaer) System.out.print(r + " ");
            System.out.println();
        }

        // Min/Max bestimmen, Array / Collection (List, Set) + stream.min.get
        if (zahlen.size() >= 2) {
            /** Comparator.naturalOrder(): 
    Statische Methoden werden nicht vererbt wie Instanzmethoden, sie werden immer anhand ihrer definierenden Klasse aufgerufen.
    Sie gehören zum Typ, nicht zum Objekt! (TypeName.method())
*/
            CompRational min = zahlen.stream().min(Comparator.naturalOrder()).get();
            CompRational max = zahlen.stream().max(Comparator.naturalOrder()).get();
            Random zufall = new Random();
            for (int i = 0; i < 100; i++) {
                long ab = min.getN(), ad = min.getD();
                long cb = max.getN(), cd = max.getD();
                long n = 1 + zufall.nextInt(999);
                // s = min + n * (diff/1000)
                long diffZaehler = cb*ad - ab*cd;
                long diffNenner = cd*ad*1000;
                long zufZaehler = ab*diffNenner + n*diffZaehler*ad;
                CompRational zuf = new CompRational(zufZaehler, diffNenner);
                if (primaer.contains(zuf)) {
                    System.out.println("Gefunden: "+zuf);
                    primaer.remove(zuf);
                }
            }
        }
        // Könnte sein dass alle Zahlen entfernt werden

        // Visualisierung
        RedBlackTreeDrawer<CompRational> viz = new RedBlackTreeDrawer<>();
        viz.draw(primaer.getDrawableRoot());
        viz.draw(sek1.getDrawableRoot());
        viz.draw(sek2.getDrawableRoot());
    }
}
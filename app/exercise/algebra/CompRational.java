package app.exercise.algebra;

import java.lang.Comparable;

/**
 * Erweiterung von Rational, die Comparable<CompRational> implementiert.
 */
public class CompRational extends Rational implements Comparable<CompRational> {
    /**
     * Konstruktor.
     */
    public CompRational(long zaehler, long nenner) {
        super(zaehler, nenner);
    }

    /**
     * Vergleicht this mit dem übergebenen CompRational.
     * @param other Das andere CompRational-Objekt.
     * @return negativ, wenn this < other; 0, wenn gleich; positiv, wenn this > other
     */
    @Override
    public int compareTo(CompRational other) {
        long a = this.getN();
        long b = this.getD();
        long c = other.getN();
        long d = other.getD();
        // a/b < c/d   <=>   a*d < c*b
        long links = a * d;
        long rechts = c * b;
        return Long.compare(links, rechts);//In Comparable ist so definiert also muss Datentyp.(zahl1,zahl2) stehen 
        //Long.compare() ist sicherer als Integer.compare() bei großen Zahlen
    }

    /**
     * Stellt sicher, dass equals und compareTo konsistent sind.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CompRational)) return false;
        CompRational other = (CompRational)obj;
        return this.g                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     etN() == other.getN() && this.getD() == other.getD();
    }

    @Override
    public int hashCode() {
        return Long.hashCode(getN()) * 31 + Long.hashCode(getD());
    }
}
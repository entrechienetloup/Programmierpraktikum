package app.exercise.algebra;


//Repräsentiert normale rationale Zahlen (Brüche) im gekürzten Format.
//Zähler und Nenner werden stets gekürzt gespeichert. Der Nenner ist immer positiv.

public class Rational extends BasisFraction implements Cloneable {
    private long zaehler;
    private long nenner;

    public Rational(long zaehler, long nenner) {
        setND(zaehler, nenner);
    }

    // Leerer Konstruktor für Testzwecke
    public Rational() {
        this(0,1);
    }

    // Kürzt Bruch und macht Nenner positiv
    @Override
    protected void setND(long zaehler, long nenner) {
        if (nenner == 0) throw new ArithmeticException("Nenner darf nicht 0 sein");
        if (nenner < 0) {
            zaehler = -zaehler;
            nenner = -nenner;
        }
        long teiler = ggT(Math.abs(zaehler), nenner);
        this.zaehler = zaehler / teiler;
        this.nenner = nenner / teiler;
    }

    // Euklid
    private long ggT(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a > 0 ? a : -a;
    }

    @Override
    public long getN() { return zaehler; }

    @Override
    public long getD() { return nenner; }

    @Override
    public Fractional negation() {
        return new Rational(-this.zaehler, this.nenner);
    }

    @Override
    public Fractional reciprocal() {
        if (this.zaehler == 0)
            throw new ArithmeticException("Kehrwert zu 0 nicht definiert");
        return new Rational(this.nenner, this.zaehler);
    }
 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Fractional)) return false;
        Fractional f = (Fractional) obj;
        return this.getN() == f.getN() && this.getD() == f.getD();
    }

    @Override
    public int hashCode() {
        return Long.hashCode(zaehler) * 31 + Long.hashCode(nenner);
    }

    @Override
    public Rational clone() {
        return new Rational(this.zaehler, this.nenner);
    }

    @Override
    public String toString() {
        if (nenner == 1) return "" + zaehler;
        return zaehler + "/" + nenner;
    }
}
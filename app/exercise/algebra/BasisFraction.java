package app.exercise.algebra;

// Keine Objekt- oder Klassenvariablen. Dient als Grundlage für Konkrete Klassen.
public abstract class BasisFraction implements Fractional {

    protected abstract void setND(long zaehler, long nenner);

    @Override
    public void add(Fractional operand) {
        long zaehlerNeu = this.getN() * operand.getD() + operand.getN() * this.getD();
        long nennerNeu = this.getD() * operand.getD();
        setND(zaehlerNeu, nennerNeu);
    }

    @Override
    public void sub(Fractional operand) {
        this.add(operand.negation()); // addiert das additive Inverse von operand
    }

    @Override
    public void mul(Fractional operand) {
        setND(this.getN() * operand.getN(), this.getD() * operand.getD());
    }

    @Override
    public void div(Fractional operand) {
        this.mul(operand.reciprocal());
    }
}
public final class PolynomialGF2 implements Cloneable {
    private final boolean[] coeffs;

    public boolean[] toArray() {
        return coeffs.clone();//clone statt this.coeffs da immutable
    }
    @Override
    public PolynomialGF2 clone() {
        return new PolynomialGF2(this.coeffs); // neue Instanz mit Kopie der Koeffizienten
    }

    public static final PolynomialGF2 ZERO = new PolynomialGF2(new boolean[0]);
    public static final PolynomialGF2 ONE = new PolynomialGF2(new boolean[] {true});
    
    //default
    public PolynomialGF2() {
        this.coeffs = ONE.coeffs;
    }
    //trim
    public PolynomialGF2(boolean[] inp) {
        boolean[] trimmed = trim(inp);
        this.coeffs = trimmed;
    }
    private static boolean[] trim(boolean[] arr) {
        int last = arr.length-1;
        while(last >= 0 && !arr[last]) last--;
        if(last < 0) return new boolean[0];
        boolean[] out = new boolean[last+1];
        System.arraycopy(arr,0,out,0,last+1);
        return out;
    }
    
    public boolean isZero() {
        return coeffs.length == 0;
    }
    public boolean isOne() {
        return coeffs.length == 1 && coeffs[0];
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;//identisch da die aufs gleiche Objekt zeigen
        if(!(obj instanceof PolynomialGF2)) return false;
        PolynomialGF2 o = (PolynomialGF2)obj;//casten da Compiler obj immer noch als Object betrachtet
        if(this.coeffs.length != o.coeffs.length) return false;
        for(int i=0; i<coeffs.length; i++)
            if(this.coeffs[i] != o.coeffs[i]) return false;
        return true;
    }
    @Override
    public String toString() {
        if(isZero()) return "0";
        StringBuilder sb = new StringBuilder();
        for(int i=coeffs.length-1; i>=0; i--) {
            if(coeffs[i]) {
                if(sb.length() > 0) sb.append(" + ");
                if(i == 0) sb.append("1");
                else if(i == 1) sb.append("x");
                else sb.append("x^").append(i);
            }
        }
        return sb.toString();
    }
    @Override
    public int hashCode() {
        // Dualcode, bsp x^3 + x + 1 : coeffs[]={1,1,0,1}
        int h = 0;
        for(int i=0; i<coeffs.length; i++) {
            if(coeffs[i]) h |= (1 << i);//um eine Stelle nach links schieben
        }
        return h;
    }
    public PolynomialGF2 plus(PolynomialGF2 other) {
        int max = Math.max(this.coeffs.length, other.coeffs.length);
        boolean[] res = new boolean[max];

        for(int i=0; i<max; i++) {
            boolean a = i < this.coeffs.length ? this.coeffs[i] : false;
            boolean b = i < other.coeffs.length ? other.coeffs[i] : false;
            res[i] = a ^ b;
        }

        return new PolynomialGF2(res);
    }
    public PolynomialGF2 times(PolynomialGF2 other) {//Im Körper GF(2), Koeffizienten entweder 0 oder 1
        if(this.isZero() || other.isZero())
            return ZERO;
        boolean[] result = new boolean[this.coeffs.length + other.coeffs.length - 1];
        for(int i=0; i<this.coeffs.length; i++) {
            if(!this.coeffs[i]) continue;//skip 0-Koeffizienten
            for(int j=0; j<other.coeffs.length; j++) {
                if(other.coeffs[j])
                    result[i+j] ^= true; // GF(2): Addition entspricht XOR, false (0) ^ true (1) = true, true ^ true = false
            }
        }
        return new PolynomialGF2(result);
    }

    /**
     * Modulo-Division (Rest) nach Division durch "modulus"
     */
    public PolynomialGF2 mod(PolynomialGF2 modulus) {//beispielsweise x^4+x^3+x mod x^3+x+1
        if(modulus.isZero())
            throw new ArithmeticException("Division durch Null-Polynom");
        boolean[] dividend = this.coeffs.clone();
        int divDeg = degree();//bsp 4
        int modDeg = modulus.degree();//bsp 3
        while(divDeg >= modDeg && divDeg >= 0) {//hör auf bei x^2+x+1 (Endergebnis) da 2 kleiner als 3
            if(dividend[divDeg]) {//wenn der höchste Koeffizient 1 ist, dann
                for(int i=0; i<=modDeg; i++) {
                    dividend[divDeg-modDeg + i] ^= modulus.coeffs[i];//aufeinanderfolgende Stellen XORen
                }
            }
            divDeg--;
        }
        return new PolynomialGF2(dividend);
    }

    /**
     * Multipliziert das Polynom mit x^k (k >= 0) durch Verschiebung der Koeffizienten.
     */
    public PolynomialGF2 shift(int k) {
        if (k < 0) throw new IllegalArgumentException("Negativer Shift nicht definiert.");
        if (this.isZero()) return ZERO;
        boolean[] res = new boolean[this.coeffs.length + k];
        System.arraycopy(this.coeffs, 0, res, k, this.coeffs.length);
        return new PolynomialGF2(res);
    }

    public int degree() {
        return isZero() ? -1 : coeffs.length - 1;
    }
    

    
    
}
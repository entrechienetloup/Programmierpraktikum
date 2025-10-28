public class Test1 {
    public static void main(String[] args) {

        // Test 1: Potenzen von x, Hashcode und Ausgabe
        PolynomialGF2[] p = new PolynomialGF2[8];
        boolean[] start = {false, true};   // x
        p[0] = PolynomialGF2.ONE;
        p[1] = new PolynomialGF2(start);

        for(int i=2; i<8; i++)
            p[i] = p[i-1].times(p[1]);

        boolean[] mod = {true, true, false, true}; // x^3 + x + 1
        PolynomialGF2 modulus = new PolynomialGF2(mod);

        // Potenzen von x mod m(x)
        //System.out.println("Potenzmodulo mit m(x) = x^3 + x + 1:");
        PolynomialGF2 x = p[1];
        PolynomialGF2 y = PolynomialGF2.ONE;
        for(int i=0; i<7; i++) {
            PolynomialGF2 z = y.mod(modulus);
            System.out.printf("%d | %d | %s\n", i, z.hashCode(), z);
            y = y.times(x);
        }
    }
}
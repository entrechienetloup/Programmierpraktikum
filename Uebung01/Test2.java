public class Test2 {
    public static void main(String[] args) {
        // Generator g(x) = x + 1
        PolynomialGF2 g = new PolynomialGF2(new boolean[]{true, true});

        // Irreduzibles Polynom m(x) = x^8 + x^4 + x^3 + x + 1
        PolynomialGF2 modulus = new PolynomialGF2(
            new boolean[]{true, true, false, true, true, false, false, false, true}
        );

        // Anzahl Elemente (exkl. 0)
        int elems = 255; // 2^8 - 1

        // Exponentialtabelle berechnen
        PolynomialGF2[] pows = new PolynomialGF2[elems];
        PolynomialGF2 one = PolynomialGF2.ONE;
        pows[0] = one;
        for(int i=1; i<elems; i++)
            pows[i] = pows[i-1].times(g).mod(modulus);

        for (int j = 0; j < 16; j++)
            System.out.printf("%3x", j);//zumindest 3 Zeichen lang, linksbündig
        System.out.println();

        for (int i = 0; i < 16; i++) {
            System.out.printf("%x |", i); // Zeilen (hohe Ziffern)
            for (int j = 0; j < 16; j++) {
                int idx = i*16 + j;
                if(idx >= pows.length)
                    System.out.print("   ");
                else
                    System.out.printf(" %02x", pows[idx].hashCode() & 0xff);//%02x , min. 2 Zeichen, füllen mit Nullen statt Leerzeichen
            }
            System.out.println();
        }
    }
}
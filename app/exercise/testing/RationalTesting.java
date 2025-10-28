package app.exercise.testing;

import app.exercise.algebra.Rational;
import app.exercise.algebra.Fractional;

public class RationalTesting {
    public static void main(String[] args) {
        // Zwei Bruchobjekte
        Rational bruch1 = new Rational(2, 3);
        Rational bruch2 = new Rational(5, 6);

        System.out.println("Start: bruch1 = "+bruch1+", bruch2 = "+bruch2);

        // Addition
        bruch1.add(bruch2);
        System.out.println("1. Addition: "+bruch1); // 2/3 + 5/6 = 3/2

        // Subtraktion
        bruch1.sub(new Rational(1,2));
        System.out.println("2. Subtraktion: "+bruch1);

        // Multiplikation
        bruch2.mul(new Rational(-3,7));
        System.out.println("3. Multiplikation: "+bruch2);

        // Division
        bruch2.div(new Rational(1,3));
        System.out.println("4. Division: "+bruch2);

        // Kehrwert und Negation
        Rational b3 = (Rational) bruch1.reciprocal();
        System.out.println("Kehrwert von bruch1: "+b3);

        Rational b4 = (Rational) bruch2.negation();
        System.out.println("Negation von bruch2: "+b4);

        // Test clone, equals, hashCode
        Rational klon = bruch1.clone();
        System.out.println("Klon: "+klon);
        System.out.println("Klon equals bruch1: "+klon.equals(bruch1));
        System.out.println("hashCode Vergleich: "+klon.hashCode()+" / "+bruch1.hashCode());
    }
}
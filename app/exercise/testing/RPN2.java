package app.exercise.testing;

import app.exercise.algebra.Fractional;
import app.exercise.algebra.Rational;
import java.util.Stack;

public class RPN2 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Bitte einen RPN-Ausdruck angeben (Bsp: 2 3 + 4 /)");
            return;
        }

        Stack<Fractional> stapel = new Stack<>();
        for (String token : args) {
            if (token.matches("\\d+")) {
                stapel.push(new Rational(Long.parseLong(token), 1));
            } else if ("+".equals(token) || "-".equals(token) || "*".equals(token) || "/".equals(token)) {
                if (stapel.size() < 2) {
                    System.err.println("Zu wenige Operanden für Operator: " + token);
                    return;
                }
                Fractional b = stapel.pop();
                Fractional a = stapel.pop();
                // a <op> b
                Rational erg;
                switch (token) {
                    case "+":
                        erg = new Rational(a.getN(), a.getD());
                        erg.add(b);
                        stapel.push(erg);
                        break;
                    case "-":
                        erg = new Rational(a.getN(), a.getD());
                        erg.sub(b);
                        stapel.push(erg);
                        break;
                    case "*":
                        erg = new Rational(a.getN(), a.getD());
                        erg.mul(b);
                        stapel.push(erg);
                        break;
                    case "/":
                        erg = new Rational(a.getN(), a.getD());
                        erg.div(b);
                        stapel.push(erg);
                        break;
                }
            } else {
                System.err.println("Ungültiger Token: '" + token + "'");
                return;
            }
        }
        if (stapel.size() != 1) {
            System.err.println("Ungültiger Ausdruck: Stack Größe am Ende ist " + stapel.size());
        } else {
            System.out.println("Ergebnis: " + stapel.peek());
        }
    }
}
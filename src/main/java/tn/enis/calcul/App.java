package tn.enis.calcul;

public class App {

    public int addition(int a, int b) {
        return a + b;
    }

    public int multiplication(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        App calcul = new App();

        System.out.println("Addition : " + calcul.addition(5, 3));
        System.out.println("Multiplication : " + calcul.multiplication(5, 3));
    }
}

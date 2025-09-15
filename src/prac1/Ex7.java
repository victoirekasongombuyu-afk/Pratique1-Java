package prac1;

public class Ex7 {
    public static void main(String[] args) {
        int n = 5; // exemple
        int result = factorial(n);
        System.out.println("Factoriel de " + n + " = " + result);
    }

    // Méthode pour calculer le factoriel
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}

package prac1;

public class Ex6 {
    public static void main(String[] args) {
        System.out.println("10 premiers termes de la suite harmonique :");
        for (int i = 1; i <= 10; i++) {
            double h = 1.0 / i;
            System.out.printf("1/%d = %.3f%n", i, h);
        }
    }
}

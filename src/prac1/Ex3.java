
package prac1;

public class Ex3 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50}; // tableau d'entiers

        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i]; // on additionne
        }

        double average = (double) sum / numbers.length;

        System.out.println("Somme = " + sum);
        System.out.println("Moyenne = " + average);
    }
}


package prac1;
import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Taille du tableau: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Entrez " + n + " entiers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0, i = 0;
        while (i < n) {
            sum += arr[i];
            i++;
        }

        int min = arr[0], max = arr[0], j = 0;
        do {
            if (arr[j] < min) min = arr[j];
            if (arr[j] > max) max = arr[j];
            j++;
        } while (j < n);

        System.out.println("Somme = " + sum);
        System.out.println("Min = " + min);
        System.out.println("Max = " + max);
    }
}

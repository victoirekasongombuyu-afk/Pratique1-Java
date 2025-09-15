package prac1;
import java.util.Scanner;

public class Ex5 {

        public static void main(String[] args) {
            // 5. Affichage des arguments de la ligne de commande avec for
            System.out.println("Arguments de la ligne de commande :");
            for (int i = 0; i < args.length; i++) {
                System.out.println("Argument " + (i + 1) + " : " + args[i]);
            }
        }
    }
// Pour exécuter avec des arguments :
// java Exercice5 arg1 arg2 arg3

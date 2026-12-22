package plusoumoins;

import java.util.Scanner;

public class PlusOuMoins {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nombreSecret = 42;
        int proposition = 0;
        int essais = 0;

        System.out.println("Bienvenue au jeu du Plus ou Moins !");

        while (proposition != nombreSecret) {
            System.out.println("Devine le nombre entre 1 et 100 :");
            proposition = sc.nextInt();
            essais = essais + 1;

            if (proposition < nombreSecret) {
                System.out.println("C'est plus !");
            } else if (proposition > nombreSecret) {
                System.out.println("C'est moins !");
            }
        }

        System.out.println("Bravo, tu as trouvé en " + essais + " essais !");
    }
}
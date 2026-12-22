package plusoumoins;

import java.util.Scanner;

public class PlusOuMoins {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nombreSecret = 42;

        System.out.println("Bienvenue au jeu du Plus ou Moins !");
        System.out.println("Devine le nombre entre 1 et 100 :");
        int proposition = sc.nextInt();

        if (proposition < nombreSecret) {
            System.out.println("C'est plus !");
        } else if (proposition > nombreSecret) {
            System.out.println("C'est moins !");
        } else {
            System.out.println("Bravo, tu as trouvé !");
        }
    }
}
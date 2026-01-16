package Datentaeger;

import java.util.Scanner;

/**
 * Created: 15.09.2022
 *
 * @author Maximilian Ertl (maxer)
 */
public class Main {
    public static void main(String[] args) {
        Datentraeger cd = new CD("Die besten Hits", 15.99, 1000 ,true);
        Datentraeger dvd = new DVD("John Wick 3", 19.99, 5000, '+');

        System.out.println(cd.toString());
        System.out.println(dvd.toString());

        dvd.setTitel("Der unglaubliche Hulk");
        System.out.println();
        System.out.println(dvd.toString());
        try {
            cd.setPreis(-13);
        } catch (WertNegativException negativ) {
            System.out.println("Wert NEGATIV!");
        }

        System.out.println();
        System.out.print("Titel : ");
        Scanner scanner = new Scanner(System.in);
        String title = scanner.next();
        System.out.print("Preis : ");
        Scanner scanner2 = new Scanner(System.in);
        double preis = scanner.nextDouble();
        System.out.print("Speichergroesse : ");
        Scanner scanner3 = new Scanner(System.in);
        int megaByteGroesse = scanner.nextInt();

        Datentraeger datentraeger = new Datentraeger(title, preis, megaByteGroesse);
        System.out.println("------------------------------------------------------------------------");
        System.out.println(datentraeger.toString());
    }
}

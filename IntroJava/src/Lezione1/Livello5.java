package Lezione1;

import java.util.Scanner;

public class Livello5 {
    /***
     * Lezione1.Esercizi sintesi e bonus Scanner
     * Combinare tipi, cast, parse, stringhe e operatori in problemi completi
     */
    public static void main(String[] args) {
        System.out.println("----- Esercizio 1 ------");
        final double IVA = 22.0;
        double prezzo = 80.0;
        System.out.println("Totale con IVA: " + (prezzo + (IVA / 100 * prezzo)));

        System.out.println("\n----- Esercizio 2 ------");
        int v1 = 8;
        int v2 = 7;
        int v3 = 10;
        int mediaIntera = (v1 + v2 + v3) / 3;
        double mediaDouble = (v1 + v2 + v3) / 3.0;
        System.out.println("Media voti - Media intera: " + mediaIntera + " - Media decimale: " + mediaDouble);

        System.out.println("\n----- Esercizio 3 ------");
        int celsius = 37;
        int fahrenheit = celsius * 9 / 5 + 32;
        double fDouble = (double)celsius * 9 / 5 + 32;
        System.out.println("Celsius 37 = " + fahrenheit + "F  e " + fDouble + "F" );

        System.out.println("\n----- Esercizio 4 ------");
        String a = "   120   ";
        String b = "  35    ";
        System.out.println(a.trim() + " + " + b.trim() + " = " + (Integer.parseInt(a.trim()) + Integer.parseInt(b.trim())));

        System.out.println("\n----- Esercizio 5 ------");
        int importo = 87;
        int da50 = importo / 50;
        importo = importo % 50;
        int da20 = importo / 20;
        importo = importo % 20;
        int da10 = importo / 10;
        importo %= 10;
        int da5 = importo / 5;
        importo %= 5;
        int da2 = importo / 2;
        importo %= 2;
        int da1 = importo;

        System.out.println("87 resto con: \nBanconote da 50: " + da50 +
                "\nBanconote da 20: " + da20 +
                "\nBanconote da 10: " + da10 +
                "\nBanconote da 5: " + da5 +
                "\nMonete da 2: " + da2 +
                "\nMonete da 1: " + da1
        );

        System.out.println("\n----- Esercizio 6 ------");
        // Dato un numero stampare le migliaia, centinaia, decine e unità
        // poi la somme delle cifre
        int n = 4729;
        int migliaia = n / 1000;
        n %= 1000;
        int centinaia = n / 100;
        n %= 100;
        int decine = n / 10;
        n %= 10;
        int unita = n;
        System.out.println("4729 \nMigliaia: " + migliaia + "\nCentinaia: " + centinaia +
                "\nDecine: " + decine + "\nUnità: " + unita);
        System.out.println("Somma: " + (migliaia + centinaia + decine + unita));

        System.out.println("\n----- Esercizio Bonus ------");
        Scanner scanner = new Scanner(System.in);
        System.out.println("B1.Come ti chiami?");
        String nome = scanner.nextLine();
        System.out.println("Ciao, " + nome + " !");

        System.out.println("B2.Inserire primo numero intero:");
        int num1 = Integer.parseInt(scanner.nextLine());
        System.out.println("Inserire secondo numero intero: ");
        int num2 = Integer.parseInt(scanner.nextLine());
        System.out.println("Somma=" + (num1 + num2) + " Differenza=" + (num1 - num2) + " Prodotto=" +
                (num1 * num2) + " Quoziente=" + (num1 / num2) + " Resto=" + num1%num2);

        System.out.println("B3.Inserire il raggio:");
        double raggio = Double.parseDouble(scanner.nextLine());
        final double PI = 3.14;
        System.out.println("Area cerchio: " + raggio * PI);

        System.out.println("B4.Inserire dei secondi: ");
        int secondi = Integer.parseInt(scanner.nextLine());
        int ore = secondi / 3600;
        secondi %= 3600;
        int minuti = secondi / 60;
        secondi %= 60;
        System.out.println(secondi + "sono: " + ore + " ore "+ minuti+" minuti "+ secondi +" secondi");

        System.out.println("B5.Anagrafica. Inserire il nome:");
        String name = scanner.nextLine();
        System.out.println("Età:");
        int age = scanner.nextInt(); //se inverto la lettura (prima nextInt) salta la seguente lettura
        System.out.println("Ciao "+  name + " con " + age + " anni.");


    }
}

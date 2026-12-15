package Ripasso;

import java.util.Scanner;

public class GiorniSettimana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci un numero da 1 a 7:");
        int num = scanner.nextInt();
        String settimana = switch (num) {
            case 1 -> "Lunedì";
            case 2 -> "Martedì";
            case 3 -> "Mercoledì";
            case 4 -> "Giovedì";
            case 5 -> "Venerdì";
            case 6 -> "Sabato";
            case 7 -> "Domenica";
            default -> "Numero non valido! Inserisci un valore tra 1 e 7";
        };
        System.out.println(settimana);
    }
}

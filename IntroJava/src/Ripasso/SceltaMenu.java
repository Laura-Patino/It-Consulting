package Ripasso;

import java.time.LocalDate;
import java.util.Scanner;

public class SceltaMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int scelta = 0;
        do {
            System.out.println("1. Saluta");
            System.out.println("2. Mostra data");
            System.out.println("3. Esci");
            System.out.println("Scegli un'opzione:");
            scelta = sc.nextInt();

            switch (scelta) {
                case 1 -> System.out.println("Ciao");
                case 2 -> System.out.println("Data di oggi " + LocalDate.now());
                case 3 -> System.out.println("Arrivederci");
                default -> System.out.println("Opzione non valida!");
            }
        } while (scelta != 3);
    }
}

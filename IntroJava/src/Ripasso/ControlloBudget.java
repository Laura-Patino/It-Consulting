package Ripasso;

import java.util.Scanner;

public class ControlloBudget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Inserisci il tuo saldo attuale: ");
        double saldoConto = sc.nextDouble();
        System.out.println("Costo dell'oggetto da comprare: ");
        double prezzo = sc.nextDouble();

        if (prezzo > saldoConto) {
            System.out.println("Fermati! Non hai abbastanza soldi per questo acquisto.");
        } else if (prezzo == saldoConto) {
            System.out.println("Puoi comprarlo, ma il tuo conto rimarrà a zero!");
        } else {
            double saldoRimanente = saldoConto - prezzo;
            System.out.println("Acquisto approvato! Ti rimarranno " + saldoRimanente + " Euro.");
            System.out.printf("(Printf) Acquisto approvato. Rimangono %.2f Euro. %n", saldoRimanente);
        }
    }
}

package Ripasso;

import java.util.Scanner;

public class TariffaParcheggio {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Quante ore di sosta?");
        int oraSosta = Integer.parseInt(s.nextLine());
        System.out.println("Che tipo di veicolo è?");
        String tipoVeicolo = s.nextLine();
        double totDaPagare = 0;

        if (tipoVeicolo.equalsIgnoreCase("Moto")) {
            totDaPagare = oraSosta * 1.50;
        } else if (tipoVeicolo.equalsIgnoreCase("auto")) {
            if (oraSosta <= 2) {
                totDaPagare = oraSosta * 2.00;
            } else {
                totDaPagare = 2 * 2.00 + (oraSosta - 2 * 1.00);
            }
        } else {
            System.out.println("Veicolo non riconosciuto.");
        }
        System.out.printf("Prezzo totale da pagare: %.2f %n", totDaPagare);

    }
}

package Ripasso;

import java.util.Scanner;

public class ConvertitoreValute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inserire una cifra in Euro da convertire");
        double cifra = sc.nextDouble();
        System.out.println("Sceglie la valuta di conversione: \n" +
                "1) Dollari (USD) \n2) Sterlina (GBP) \n3) Yen (JPY) \n4) Franco Svizzero (CHF)");
        int scelta = sc.nextInt();
        switch (scelta) {
            case 1:
                System.out.println("Convertiti in " + cifra * 1.09 + " dollari americani");
                break;
            case 2:
                System.out.printf("Convertiti in %.2f sterline britanniche", cifra * 0.86);
                break;
            case 3:
                System.out.println("Convertiti in " + cifra * 162.50 + " yen giapponesi");
                break;
            case 4:
                System.out.println("Convertiti in " + cifra * 0.95 + " franchi svizzeri");
                break;
            default:
                System.out.println("Valuta non conosciuta.");

        }
    }
}

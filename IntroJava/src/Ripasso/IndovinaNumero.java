package Ripasso;

import java.util.Scanner;

public class IndovinaNumero {

    public static void main(String[] args) {
        final String PAROLA_CHIAVE = "Java2026";
        Scanner s = new Scanner(System.in);
        String tentativo = "";
        while (!tentativo.equals(PAROLA_CHIAVE)) {
            System.out.println("Indovina la password:");
            tentativo = s.nextLine();
        }
        System.out.println("Accesso consentito!");
    }
}

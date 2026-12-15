package Ripasso;

import java.util.Scanner;

public class GestioneVoti {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quanti studenti ci sono in classe?");
        int numStudenti = Integer.parseInt(scanner.nextLine());
        int[] classe = new int[numStudenti];

        int sommaVoti = 0;
        int votoMinimo = Integer.MAX_VALUE;
        int votoMassimo = Integer.MIN_VALUE;
        int sufficienti = 0;

        for (int i = 0; i < classe.length; i++){
            System.out.println("Inserisci il voto dello studente " + (i+1));
            int voto = Integer.parseInt(scanner.nextLine());
            while (voto < 1 || voto > 10) {
                System.out.println("Voto errato. Inserirne uno corretto: ");
                voto = Integer.parseInt(scanner.nextLine());
            }
            classe[i] = voto;
            sommaVoti += voto;

            if (voto >= 6) sufficienti++;
            if (voto > votoMassimo) votoMassimo = voto;
            else if (voto < votoMinimo) votoMinimo = voto;
        }

        System.out.println("Statistiche della classe");
        System.out.println("Media dei voti: " + sommaVoti/classe.length);
        System.out.println("Voto più alto: " + votoMassimo);
        System.out.println("Voto più basso: " + votoMinimo);
        System.out.println("Studenti con la sufficienza: " + sufficienti);

        System.out.println("Desideri modificare il voto di uno studente? (si/no)");
        String scelta = scanner.nextLine();
        if (scelta.equalsIgnoreCase("si")) {
            System.out.println("Scegli lo studente (1-"+ classe.length+ "):");
            int indiceStudente = Integer.parseInt(scanner.nextLine());

            if (indiceStudente < 0 || indiceStudente > classe.length) {
                System.out.println("Studente non presente");
            } else {
                System.out.println("Con quale voto?");
                classe[indiceStudente-1] = scanner.nextInt();
                System.out.println("Voto aggiornato. Ecco i voti della classe:");
            }
        }


        System.out.println("Voti della classe:");
        for (int i = 0; i < classe.length; i++) {
            System.out.println("Studente " + (i+1) + ": " + classe[i]);
        }

    }
}

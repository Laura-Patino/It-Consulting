package Ripasso;

import java.util.Scanner;

public class StatisticheClasse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int conteggioVoti = 0;
        double somma = 0;
        double votoMassimo = Integer.MIN_VALUE;
        double votoMinimo = Integer.MAX_VALUE;
        int promossi = 0;
        int bocciati = 0;

        while (true){
            System.out.println("Inserisci un voto (intero o decimale). Per terminare -1");
            double voto = sc.nextDouble();

            if (voto == -1) {
                break;
            }
            if (voto < 1 || voto > 10) {
                System.out.println("Voto non valido");
                continue;
            }

            conteggioVoti++;
            somma += voto;

            if (voto > votoMassimo) {
                votoMassimo = voto;
            } else if (voto < votoMinimo) {
                votoMinimo = voto;
            }

            if (voto >= 6) promossi++;
            else bocciati++;
        }

        System.out.println("Statistiche voti: ");
        System.out.println("Totale voti validi inseriti: " + conteggioVoti);
        System.out.printf("Media dei voti: %.2f %n", somma/conteggioVoti);
        System.out.printf("Voto più alto %.2f e voto più basso %.2f %n", votoMassimo, votoMinimo);
        System.out.println("Studenti promossi: " + promossi);
        System.out.println("Studenti bocciati: " + bocciati);
    }
}

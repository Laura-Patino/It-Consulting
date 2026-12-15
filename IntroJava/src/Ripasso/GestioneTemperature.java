package Ripasso;

import java.util.Scanner;

public class GestioneTemperature {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Quanti giorni della settimana vuoi analizzare? [1-7]");
        double[] temperature = new double[Integer.parseInt(s.nextLine())];

        double newTemp = 0;
        double somma = 0;
        double temperaturaPiuCalda = Double.MIN_VALUE;
        double temperaturaPiuFredda = Double.MAX_VALUE;
        int giorniSopraZero = 0;

        for (int i = 0; i < temperature.length; i++) {
            do {
                System.out.println("Inserisci la temperatura per il " + (i+1) + "° giorno");
                newTemp = Double.parseDouble(s.nextLine());
                if (newTemp < -50 || newTemp > 50) {
                    System.out.println("Temperatura errata! Riprova.");
                }
            } while (newTemp < -50 || newTemp > 50);
            temperature[i] = newTemp;

            somma += newTemp;

            if (newTemp > temperaturaPiuCalda) temperaturaPiuCalda = newTemp;
            else if (newTemp < temperaturaPiuFredda) temperaturaPiuFredda = newTemp;

            if (newTemp > 0) giorniSopraZero++;
        }

        System.out.println("---statistiche temperature---");
        System.out.println("Temperatura media: " + somma/temperature.length);
        System.out.println("Temperatura più calda: " + temperaturaPiuCalda);
        System.out.println("Temperatura più fredda: " + temperaturaPiuFredda);
        System.out.println("Num giorni sopra lo zero: " + giorniSopraZero);

        System.out.println("Vuoi modificare la temperatura di un giorno? (si/no)");
        String scelta = s.nextLine();
        if (scelta.equalsIgnoreCase("si")) {
            System.out.println("Inserisce l'indice del giorno [0-" + (temperature.length-1) + "]");
            int indiceTemp = s.nextInt();

            if (indiceTemp >= 0 && indiceTemp < temperature.length-1) {
                System.out.println("Inserire la nuova temperatura: ");
                temperature[indiceTemp] = s.nextDouble();
            } else {
                System.out.println("Indice errato!");
            }
        }

        System.out.println("---Lista delle temperature---");
        for (int i = 0; i < temperature.length; i++) {
            System.out.println("Temperatura del giorno " + i + ": " + temperature[i] + "°C");
        }
    }
}

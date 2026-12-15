package Ripasso;

public class AnalisiTemperature {
    /// Scrivi un programma che analizzi le temperature registrate in una città
    /// durante una settimana, calcola la media e verifica quali giorni hanno
    /// superato una determinata soglia critica.
    public static void main() {
        double[] temperatureSettimana = {18.5, 22.0, 25.5, 31, 29.8, 15.2, 24};
        double somma = 0;

        for (double temperatura : temperatureSettimana) {
            somma += temperatura;
            if (temperatura > 28) {
                System.out.println("Allerta Caldo");
            }
        }

        double media = somma / temperatureSettimana.length;
        if (media > 20) {
            System.out.println("Settimana calda");
        } else {
            System.out.println("Settimana fresca");
        }


    }
}

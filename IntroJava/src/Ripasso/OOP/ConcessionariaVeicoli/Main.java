package Ripasso.OOP.ConcessionariaVeicoli;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Veicolo> veicoli = new ArrayList<>(List.of(
                new Automobile("ABC123", "Fiat Panda", 30, 5),
                new Automobile("ZXC987", "Volkswagen Golf", 45, 5),
                new Motocicletta("AQZ678", "Honda SH", 20, true)
        ));
        int[] giorni = {10, 3, 4};

        veicoli.get(0).aggiungiServizio("Pulizia", 10);
        veicoli.get(2).aggiungiServizio("Assicurazione Base");

        for (int i = 0; i < veicoli.size(); i++) {
            Veicolo v = veicoli.get(i);
            System.out.printf("%s: %d giorni -> totale %.2f euro. %n",
                    v.getModello(), giorni[i], v.calcolaNoleggio(giorni[i])
            );
        }

    }
}

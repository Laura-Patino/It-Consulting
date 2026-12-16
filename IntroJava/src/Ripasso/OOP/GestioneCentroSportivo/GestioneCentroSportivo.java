package Ripasso.OOP.GestioneCentroSportivo;

import java.util.ArrayList;
import java.util.List;

public class GestioneCentroSportivo {

    public static void main(String[] args) {
        // Prenotazioni[] arrayPrenotazioni = { elementi ... }
        List<Prenotazione> prenotazioni = new ArrayList<>(List.of( // oppure Arrays.asList( elementi... )
                new PrenotazioneCampoCoperto("123","Mario",2,10,true),
                new PrenotazioneCampoCoperto("456","Luigi",2,10,false),
                new PrenotazioneCampoAllAperto("336","Emanuele",2,10,true),
                new PrenotazioneCampoAllAperto("337","Ludovico",2,10,false)
        ));

        double incassoTotaleCentro = 0;
        for (Prenotazione p : prenotazioni) {
            System.out.println(p.ottieniRiepilogo());
            double incassoPrenotazione = p.calcolaCostoTotale();
            incassoTotaleCentro += incassoPrenotazione;
            System.out.println("\tCosto totale prenotazione: " + incassoPrenotazione);
        }
        System.out.println("Incasso totale del centro sportivo: " + incassoTotaleCentro);

    }
}

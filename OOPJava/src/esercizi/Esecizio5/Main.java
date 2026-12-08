package esercizi.Esecizio5;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        LocalDate oggi = LocalDate.of(2026, 12, 3);
        Prenotazione[] prenotazioni = {
                new Prenotazione("Rossi", TipoCamera.DOPPIA, LocalDate.of(2026, 12, 20), 3),
                new Prenotazione("Bianchi", TipoCamera.DOPPIA, LocalDate.of(2026, 12, 22), 2),
                new Prenotazione("Verdi", TipoCamera.SUITE, LocalDate.of(2026, 12, 22), 2),
                new Prenotazione("Neri", TipoCamera.SINGOLA, LocalDate.of(2026, 12, 4))
        };

        for (Prenotazione p : prenotazioni) {
            System.out.println(p.getCliente() + " ha partenza " + p.getDataPartenza() + ". Costo totale = " + p.getCostoTotale());
        }

        // Check sovrapposizioni
        System.out.println();
        for (int i = 0; i  < prenotazioni.length; i++) {
            for (int j = i+1; j < prenotazioni.length; j++){
                if (prenotazioni[i].sovrappone(prenotazioni[j])) {
                    System.out.println("> Sovrapposizione in camera "+ prenotazioni[i].getTipo() +
                            ". Prenotazione di " + prenotazioni[i].getCliente() +
                            " si sovrappone con la prenotazione di " + prenotazioni[j].getCliente());
                }
            }
        }

        // Check annulla() su Neri, due volte su Rossi
        System.out.println();
        prenotazioni[3].annulla(oggi);
        prenotazioni[0].annulla(oggi);
        prenotazioni[0].annulla(oggi);
        // Ripetere il controllo di sovrapposizione tra Rossi e Bianchi
        if (prenotazioni[0].sovrappone(prenotazioni[1])) {
            System.out.println("Le prenotazioni di Rossi e Bianchi si sovrappongono");
        } else {
            System.out.println("Le prenotazioni di Rossi e Bianchi NON si sovrappongono");
        }

        System.out.println();
        double incassoComplessivoPrenotazioni = 0;
        for (Prenotazione p : prenotazioni) {
            if (!p.getAnnullata()) {
                incassoComplessivoPrenotazioni += p.getCostoTotale();
            }
        }
        System.out.println("Incasso complessivo prenotazioni non annullate = "+ incassoComplessivoPrenotazioni);
        System.out.println("Totale prenotazioni effettuate = " + Prenotazione.getPrenotazioniEffettuate());
    }

}

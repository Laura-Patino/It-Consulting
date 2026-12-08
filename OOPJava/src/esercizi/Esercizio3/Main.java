package esercizi.Esercizio3;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //LocalDate.of(2026, 11, 30);
        Abbonamento a = new Abbonamento("Mario Rossi", TipoAbbonamento.MENSILE, LocalDate.of(2026, 11, 10));
        System.out.println("Numero di abbonamenti creati: " + Abbonamento.getTotale());

        System.out.println("Numero di mesi dell'abbonamento di Mario Rossi: " + a.getMesi());
        System.out.println("Data scadenza abbonamento di Mario Rossi: " + a.getDataScadenza());
        System.out.println("Ad oggi " + LocalDate.now() + " restano al tuo abbonamento: " + a.giorniRimanenti(LocalDate.now()) + " giorni");
        System.out.println("Ad oggi " + LocalDate.now() + " il tuo abbonamento è attivo: " + !a.isScaduto(LocalDate.now()));

        //a.rinnova(LocalDate.now(), TipoAbbonamento.TRIMESTRALE);
        //System.out.println("Nuova abbonamento! Inizio: "+ a.getDataInizio() +" scadenza: " + a.getDataScadenza());

        //f) Nel main, con oggi = 02/12/2026, creare quattro abbonamenti
        //Con un ciclo stampare per ciascuno scadenza, stato (scaduto o no) e giorni rimanenti.
        LocalDate oggi = LocalDate.of(2026, 12, 3);
        Abbonamento mario = new Abbonamento("Mario", TipoAbbonamento.ANNUALE, LocalDate.of(2026, 1, 15));
        Abbonamento anna = new Abbonamento("Anna", TipoAbbonamento.TRIMESTRALE, LocalDate.of(2026, 8, 20));
        Abbonamento luca = new Abbonamento("Luca Neri", TipoAbbonamento.MENSILE, LocalDate.of(2026, 11, 25));
        Abbonamento sara = new Abbonamento("Sara", TipoAbbonamento.MENSILE, LocalDate.of(2026, 10, 31));

        Abbonamento[] abbonamenti = {mario, anna, luca, sara};
        for (Abbonamento abbonamento : abbonamenti) {
            System.out.println("Abbonamento di " + abbonamento.getIscritto() +
                    " Tipo abbonamento: " + abbonamento.getTipo());
            System.out.println(" Data Inizio: " + abbonamento.getDataInizio() +
                    " Data di scadenza: " + abbonamento.getDataScadenza());
            System.out.println(" Abbonamento scaduto: " + abbonamento.isScaduto(oggi));
            System.out.println(" Giorni rimanenti: " + abbonamento.giorniRimanenti(oggi));
        }

        //g.1) Rinnovare Anna e Luca e stampare le nuove scadenze
        abbonamenti[1].rinnova(LocalDate.now());
        abbonamenti[2].rinnova(oggi);
        System.out.println("******** abbonamenti rinnovati *******");
        for (Abbonamento abbonamento : abbonamenti) {
            System.out.println("------------------------------------");
            System.out.println("Abbonamento di " + abbonamento.getIscritto() +
                    " Tipo abbonamento: " + abbonamento.getTipo());
            System.out.println(" Data Inizio: " + abbonamento.getDataInizio() +
                    " Data di scadenza: " + abbonamento.getDataFine());
            System.out.println(" Abbonamento scaduto: " + abbonamento.isScaduto(oggi));
            System.out.println(" Giorni rimanenti: " + abbonamento.giorniRimanenti(oggi));
        }

        //g.2) stampare Abbonamento.getTotale().
        System.out.println("Numero di abbonamenti creati: " + Abbonamento.getTotale());

    }
}

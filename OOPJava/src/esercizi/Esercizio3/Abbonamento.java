package esercizi.Esercizio3;

import java.lang.classfile.constantpool.LoadableConstantEntry;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;

public class Abbonamento {
    //a) Creare la classe Abbonamento con attributi private
    // String iscritto, TipoAbbonamento tipo, LocalDate dataInizio
    // un costruttore a tre parametri e il contatore private static int totale
    // con il getter statico getTotale().
    private String iscritto;
    private TipoAbbonamento tipo;
    private LocalDate dataInizio;
    private LocalDate dataFine; //aggiunta alla traccia per migliorare rinnova()
    private static int totale = 0;

    public Abbonamento(String iscritto, TipoAbbonamento tipo, LocalDate dataInizio) {
        this.iscritto = iscritto;
        this.tipo = tipo;
        this.dataInizio = dataInizio;
        this.dataFine = getDataScadenza();
        totale++;
    }

    public static int getTotale() {
        return totale;
    }

    //b) Scrivere int getMesi() che, con uno switch,
    // restituisce 12 per ANNUALE, 3 per TRIMESTRALE, 1 per MENSILE.
    public int getMesi() {
        switch (this.tipo) {
            case TipoAbbonamento.ANNUALE -> { return 12; }
            case TipoAbbonamento.TRIMESTRALE -> { return 3; }
            case TipoAbbonamento.MENSILE -> { return 1; }
            default -> { return 0; }
        }
    }

    public String getIscritto() { return this.iscritto; }

    public TipoAbbonamento getTipo() { return this.tipo; }

    public LocalDate getDataInizio() { return this.dataInizio; }

    public LocalDate getDataFine() { return this.dataFine; }

    //c) Scrivere LocalDate getDataScadenza(), che aggiunge
    // alla data di inizio il numero di mesi dell'abbonamento (plusMonths).
    public LocalDate getDataScadenza() {
        return this.dataInizio.plusMonths(this.getMesi());
    }

    // d) Scrivere boolean isScaduto(LocalDate oggi) (la scadenza è precedente a oggi)
    // e long giorniRimanenti(LocalDate oggi),
    // che restituisce 0 se l'abbonamento è scaduto,
    // altrimenti i giorni fra oggi e la scadenza
    // (suggerimento: ChronoUnit.DAYS.between(oggi, scadenza)).
    public boolean isScaduto(LocalDate oggi){
        return this.dataFine.isBefore(oggi);
    }

    public Long giorniRimanenti(LocalDate oggi) {
        /*
         altrimenti prima calcolo i giorni rimanenti e poi controllo se scaduto
         long giorni = ChronoUnit.DAYS.between(oggi, this.getDataScadenza());
          return (giorni > 0) ? giorni : 0;
        */
        return this.isScaduto(oggi) ? 0L : ChronoUnit.DAYS.between(oggi, this.dataFine);
    }

    //e) Scrivere void rinnova(LocalDate oggi):
    // se l'abbonamento è scaduto, la nuova data di inizio è oggi;
    // altrimenti è la data di scadenza attuale (il rinnovo parte senza interruzioni).
    public void rinnova(LocalDate oggi) { //, TipoAbbonamento tipo
        if (this.isScaduto(oggi)) {
            this.dataInizio = oggi;
            this.dataFine = this.getDataScadenza();
        } else {
            //rinnovo parte dalla data di scadenza
            System.out.println("mesi da sommare -->" + this.getMesi());
            this.dataFine = this.dataFine.plusMonths(this.getMesi());
            System.out.println("La tua nuova scadenza è: " + getDataScadenza().plusMonths(this.getMesi()));
        }
        //this.tipo = tipo;
    }
}

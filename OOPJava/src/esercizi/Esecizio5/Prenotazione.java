package esercizi.Esecizio5;

import java.time.LocalDate;

public class Prenotazione {
    private String cliente;
    private TipoCamera tipo;
    private LocalDate dataArrivo;
    private int notti;
    private boolean annullata;
    private static final double TASSA_SOGGIORNO_NOTTE = 1.50;
    private static int prenotazioniEffettuate = 0;

    public Prenotazione(String cliente, TipoCamera tipo, LocalDate dataArrivo, int notti) {
        this.cliente = cliente;
        this.tipo = tipo;
        this.dataArrivo = dataArrivo;
        this.notti = notti;
        this.annullata = false;
        prenotazioniEffettuate++;
    }

    public Prenotazione(String cliente, TipoCamera tipo, LocalDate dataArrivo) {
        this(cliente, tipo, dataArrivo, 1);
    }

    public String getCliente() { return this.cliente; }
    public TipoCamera getTipo() { return this.tipo; }
    public boolean getAnnullata() { return this.annullata; }

    public double getPrezzoNotte() {
        return switch (this.tipo) {
            case SUITE -> 150.00;
            case DOPPIA -> 90.00;
            case SINGOLA -> 60.00;
        };
    }

    public LocalDate getDataPartenza() {
        return this.dataArrivo.plusDays(this.notti);
    }

    public double getCostoTotale() {
        return notti * (getPrezzoNotte() + TASSA_SOGGIORNO_NOTTE);
    }

    public boolean annulla(LocalDate oggi) {
        // return true se è consentito annullare, annullamento è consentito solo se
        //      la prenotazione non è già annullata
        //      e mancano almeno 2 giorni all'arrivo
        if (this.annullata || oggi.plusDays(2).isAfter(dataArrivo)) {
            System.out.println("NON è possibile annullare la prenotazione di " + this.cliente);
            return false;
        }
        this.annullata = true;
        System.out.println("Prenotazione di "+ this. getCliente() + " annullata");
        return true;
    }

    public boolean sovrappone(Prenotazione altra) {
        // return true solo se nessuna delle due è annullata, le camere
        // sono dello stesso tipo e i periodi si intersecano.
        // (due periodi si intersecano se l'arrivo di ciascuno precede
        //      la partenza dell'altro isBefore() ).
        if (this.annullata || altra.annullata) {
            return false;
        }
        if (this.tipo != altra.tipo) {
            return false;
        }
        return this.dataArrivo.isBefore(altra.getDataPartenza()) &&
                altra.dataArrivo.isBefore(this.getDataPartenza());
    }

    public static int getPrenotazioniEffettuate() {
        return prenotazioniEffettuate;
    }
}

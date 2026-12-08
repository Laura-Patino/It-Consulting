package esercizi.Esercizio2;

public class Ticket {
    private int id;
    private String titolo;
    private Priorita priorita;
    private Stato stato;
    private static int prossimoId = 1;

    //costruttore
    public Ticket(String titolo, Priorita priorita) {
        this.titolo = titolo;
        this.id = prossimoId++;
        this.stato = Stato.APERTO;
        this.priorita = priorita;
    }

    public static int getTicketCreati() {
        return prossimoId;
    }

    public boolean avanzaStato() {
        switch (stato) {
            case Stato.APERTO -> {
                this.stato = Stato.IN_LAVORAZIONE;
                System.out.println("Stato avanzato a " + this.stato);
                return true;
            }
            case Stato.IN_LAVORAZIONE -> {
                this.stato = Stato.CHIUSO;
                System.out.println("Stato avanzato a " + this.stato);
                return true;
            }
            case Stato.CHIUSO -> {
                System.out.println("Ticket: " + this.stato);
                return false;
            }
        }
        return false;
    }

    public int getTempoRispostaOre() {
        // d) con uno switch sulla priorità, restituisce
        // 2 ore per CRITICA, 8 per ALTA, 24 MEDIA, 72 per BASSA
        switch (this.priorita) {
            case Priorita.CRITICA -> { return 2; }
            case Priorita.ALTA -> { return 8; }
            case Priorita.BASSA -> { return 72; }
            case Priorita.MEDIA -> { return 24; }
            default -> { return 0; }
        }
    }

    public int getId() { return id; }
    public String getTitolo() { return titolo; }
    public Priorita getPriorita() { return priorita; }
    public Stato getStato() { return stato; }
}

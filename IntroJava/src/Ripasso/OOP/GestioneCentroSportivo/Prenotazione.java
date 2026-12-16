package Ripasso.OOP.GestioneCentroSportivo;

public abstract class Prenotazione {
    private String idPrenotazione;
    private String nomeCliente;
    private int durataOre;
    private double tariffaOrariaBase;

    public Prenotazione(String idPrenotazione, String nomeCliente, int durataOre, double tariffaOrariaBase) {
        this.idPrenotazione = idPrenotazione;
        this.nomeCliente = nomeCliente;
        this.durataOre = durataOre;
        this.tariffaOrariaBase = tariffaOrariaBase;
    }

    public String getIdPrenotazione() {
        return idPrenotazione;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public double getTariffaOrariaBase() {
        return tariffaOrariaBase;
    }

    public int getDurataOre() {
        return durataOre;
    }

    public void setNomeCliente(String nome) {
        this.nomeCliente = nome;
    }

    public void setDurataOre(int durataOre) {
        if (durataOre < 1) {
            System.out.println("Errore! durata in ore inferiore a 1.");
            throw new IllegalArgumentException();
        }
        this.durataOre = durataOre;
    }

    public double calcolaCostoTotale() {
        return this.durataOre * this.tariffaOrariaBase;
    }

    public String ottieniRiepilogo() {
        return "ID: " + this.idPrenotazione + " | Cliente: " + this.nomeCliente + " | Durata: " + this.durataOre;
    }
}

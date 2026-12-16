package Ripasso.OOP.ConcessionariaVeicoli;

public class Veicolo {
    private String targa;
    private String modello;
    private double prezzoGiornaliero;

    public Veicolo(String targa, String modello, double prezzoGiornaliero) {
        this.targa = targa;
        this.modello = modello;
        this.prezzoGiornaliero = prezzoGiornaliero;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public double getPrezzoGiornaliero() {
        return prezzoGiornaliero;
    }

    public void setPrezzoGiornaliero(double prezzoGiornaliero) {
        if (prezzoGiornaliero <= 0) throw new IllegalArgumentException("Errore, prezzo minore uguale a 0.");
        this.prezzoGiornaliero = prezzoGiornaliero;
    }

    public double calcolaNoleggio(int giorni) {
        return prezzoGiornaliero * giorni;
    }

    public void aggiungiServizio(String servizio, double costoServizio) {
        setPrezzoGiornaliero(this.prezzoGiornaliero + costoServizio);
        System.out.println("Aggiunto il servizio \"" + servizio + "\", ora il prezzo giornaliero è di " + getPrezzoGiornaliero());
    }

    public void aggiungiServizio(String servizio) {
        setPrezzoGiornaliero(this.prezzoGiornaliero + 5);
        System.out.println("Aggiunto servizio \"" + servizio + "\" al prezzo fisso di 5 euro.");
    }

}

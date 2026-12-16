package Ripasso.OOP.ConcessionariaVeicoli;

public class Automobile extends Veicolo{
    private int numeroPorte;

    public Automobile(String targa, String modello, double prezzoGiornaliero, int numPorte) {
        super(targa, modello, prezzoGiornaliero);
        this.numeroPorte = numPorte;
    }

    @Override
    public double calcolaNoleggio(int giorni) {
        double costoTotale = super.calcolaNoleggio(giorni);
        if (giorni > 7) costoTotale = costoTotale - (costoTotale * 0.15);
        //oppure costoTotale = costoTotale * 0.85;
        return costoTotale;
    }


}

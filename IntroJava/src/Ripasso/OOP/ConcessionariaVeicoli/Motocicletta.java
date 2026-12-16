package Ripasso.OOP.ConcessionariaVeicoli;

public class Motocicletta extends Veicolo{
    private boolean haBauletto;

    public Motocicletta(String targa, String modello, double prezzoGiornaliero, boolean haBauletto) {
        super(targa, modello, prezzoGiornaliero);
        this.haBauletto = haBauletto;
    }

    @Override
    public double calcolaNoleggio(int giorni) {
        if (haBauletto) return super.calcolaNoleggio(giorni) + 10;
        return super.calcolaNoleggio(giorni);
    }
}

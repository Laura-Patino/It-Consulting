package Ripasso.OOP.GestioneCentroSportivo;

public class PrenotazioneCampoAllAperto extends Prenotazione{
    private boolean richiedeNoleggioCasacche;

    public PrenotazioneCampoAllAperto(String idPrenotazione, String nomeCliente, int durataOre, double tariffaOrariaBase, boolean richiedeNoleggio) {
        super(idPrenotazione, nomeCliente, durataOre, tariffaOrariaBase);
        this.richiedeNoleggioCasacche = richiedeNoleggio;
    }

    @Override
    public double calcolaCostoTotale() {
        if (richiedeNoleggioCasacche) return super.calcolaCostoTotale() + (1.50 * getDurataOre());
        return super.calcolaCostoTotale();
    }

    @Override
    public String ottieniRiepilogo() {
        return super.ottieniRiepilogo() + " | Noleggio casacche attivo: " + this.richiedeNoleggioCasacche;
    }
}

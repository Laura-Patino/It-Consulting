package Ripasso.OOP.GestioneCentroSportivo;

public class PrenotazioneCampoCoperto extends Prenotazione{
    private boolean riscaldamentoAttivo;

    public PrenotazioneCampoCoperto(String idPrenotazione, String nomeCliente, int durataOre, double tariffaOrariaBase, boolean riscaldamentoAttivo) {
        super(idPrenotazione, nomeCliente, durataOre, tariffaOrariaBase);
        this.riscaldamentoAttivo = riscaldamentoAttivo;
    }

    @Override
    public double calcolaCostoTotale() {
        double costoTotale = super.calcolaCostoTotale();
        if (riscaldamentoAttivo) costoTotale += 15;

        return costoTotale;
    }

    @Override
    public String ottieniRiepilogo() {
        return super.ottieniRiepilogo() + " | Riscaldamento attivo: " + this.riscaldamentoAttivo;
    }
}

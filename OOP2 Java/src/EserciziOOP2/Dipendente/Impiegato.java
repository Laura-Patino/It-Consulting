package EserciziOOP2.Dipendente;

public class Impiegato extends Dipendente{
    private int oreStraordinario;
    private static final double TARIFFA_STRAORDINARIO = 12.0;

    public Impiegato(String nome, double stipendioBase, int straordinario) {
        //this.nome = nome; ha visibilità privata in Dipendente
        super(nome, stipendioBase);
        this.oreStraordinario = straordinario;
    }

    @Override
    public double calcolaStipendio() {
        return super.calcolaStipendio() + (this.oreStraordinario * TARIFFA_STRAORDINARIO);
    }

    @Override
    public String info() {
        return super.info() + " | ore straordinario: " + this.oreStraordinario;
    }
}

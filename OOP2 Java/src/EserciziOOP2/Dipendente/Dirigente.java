package EserciziOOP2.Dipendente;

public class Dirigente extends Dipendente {
    private double bonus;

    public Dirigente(String nome, double stipendioBase, double bonus) {
        super(nome, stipendioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcolaStipendio() {
        return super.calcolaStipendio() + this.bonus;
    }

    @Override
    public String info() {
        return super.info() + " | Bonus: " + this.bonus + " euro";
    }
}

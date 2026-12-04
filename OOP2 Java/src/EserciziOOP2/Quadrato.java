package EserciziOOP2;

public class Quadrato extends Rettangolo{
    //private double lato;

    public Quadrato(double lato){
        this("Quadrato", lato, lato);
    }

    public Quadrato(String nome, double base, double altezza) {
        super(nome, base, altezza);
    }
}

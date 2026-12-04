package EserciziOOP2;

public class Rettangolo extends Figura {
    private double base;
    private double altezza;

    public Rettangolo(String nome, double base, double altezza) {
        super(nome);
        this.base = base;
        this.altezza = altezza;
    }

    @Override
    public double area() {
        return this.base * altezza;
    }

    @Override
    public double perimetro() {
        return 2 * (base + altezza);
    }
}

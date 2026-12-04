package EserciziOOP2;

public class Cerchio extends Figura{
    private double raggio;
    private static final double PI = 3.14;

    public Cerchio(String nome, double raggio) {
        super(nome);
        this.raggio = raggio;
    }

    @Override
    public double area() {
        return PI * raggio * raggio;
    }

    @Override
    public double perimetro() {
        return 2 * PI * raggio;
    }
}

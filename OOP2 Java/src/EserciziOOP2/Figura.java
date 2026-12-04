package EserciziOOP2;

public abstract class Figura {
    private String nome;

    public Figura(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract double area();
    public abstract double perimetro();

    public String descrizione() {
        return this.nome + " | area: " + this.area() + " | perimetro: " + this.perimetro();
    }

}

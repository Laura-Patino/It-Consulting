package EserciziOOP2.Dipendente;

public class Dipendente {
    //Attributi
    private String nome;
    private double stipendioBase;

    // Costruttore
    public Dipendente(String nome, double stipendioBase) {
        this.nome = nome;
        this.stipendioBase = stipendioBase;
    }

    // Getters
    public String getNome() { return nome; }
    public double getStipendioBase() { return stipendioBase; }

    // Metodi di istanza
    public double calcolaStipendio() { return stipendioBase; }

    public String info() {
        return "Dipendente " + nome + " | stipendio: " + stipendioBase;
    }
}

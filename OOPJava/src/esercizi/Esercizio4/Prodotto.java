package esercizi.Esercizio4;

public class Prodotto {
    private String nome;
    private double prezzo;
    private int quantita;
    Categoria categoria;

    private static final int SOGLIA_RIORDINO = 5;
    private static int prodottiCreati;

    //costruttori
    public Prodotto(String nome, double prezzo, Categoria categoria) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = 0;
        this.categoria = categoria;
        prodottiCreati++;
    }

    public Prodotto(String nome, double prezzo, int quantita, Categoria categoria) {
        // Se quantità negativa, impostarla a 0
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = (quantita < 0) ? 0 : quantita;
        prodottiCreati++;
    }

    public String getNome() { return this.nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getPrezzo() { return this.prezzo; }
    public void setPrezzo(double prezzo) { if (prezzo > 0) this.prezzo = prezzo; }
    public int getQuantita() { return this.quantita; }

    public boolean rifornisci(int q) {
        if (q > 0) {
            this.quantita += q;
            System.out.println("Riforniti " + q + " " + this.getNome());
            return true;
        }
        System.out.println("Impossibile rifornire una quantità negativa");
        return false;
    }

    public boolean vendi(int q) {
        if (q < 0) return false;
        if (this.quantita < q) return false;
        this.quantita -= q;
        System.out.println("Venduti " + q + " " + this.getNome());
        return true;
    }

    public boolean daRiordinare() {
        return this.quantita < SOGLIA_RIORDINO;
    }

    public double getValoreMagazzino() {
        return this.quantita * this.prezzo;
    }

    public double getPrezzoScontato() {
        switch (this.categoria) {
            case Categoria.ELETTRONICA -> {
                return this.prezzo - (this.prezzo / 100 * 10);
            }
            case Categoria.ABBIGLIAMENTO -> {
                return this.prezzo - (this.prezzo /100 * 20);
            }
            case Categoria.ALIMENTARI -> { return this.prezzo - (this.prezzo / 100 * 5); }
            default -> {
                return  prezzo;
            }
        }
    }

    public static int getProdottiCreati() {
        return prodottiCreati;
    }
}

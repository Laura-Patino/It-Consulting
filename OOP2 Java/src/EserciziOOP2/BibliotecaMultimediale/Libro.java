package EserciziOOP2.BibliotecaMultimediale;

public class Libro extends Media{
    private String autore;
    private int pagine;

    public Libro(String titolo, int anno, String autore, int pagine) {
        super(titolo, anno);
        this.autore = autore;
        this.pagine = pagine;
    }

    @Override
    public int getGiorniPrestito() {
        return 30;
    }

    @Override
    public double getPenalGiornaliera() {
        // Penale di 0,25 euro/giorno
        return 0.25;
    }

    @Override
    public String info() {
        return super.info() + ", " + this.autore + ", " + this.pagine + " pagine.";
    }
}

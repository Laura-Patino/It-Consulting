package EserciziOOP2.BibliotecaMultimediale;

public class Film extends Media {
    private int durataMinuti;

    public Film(String titolo, int anno, int durataMinuti) {
        super(titolo, anno);
        this.durataMinuti = durataMinuti;
    }

    @Override
    public int getGiorniPrestito() {
        return 7;
    }

    @Override
    public double getPenalGiornaliera() {
        return 1;
    }

    @Override
    public String info() {
        return super.info() + ", " + this.durataMinuti + " minuti.";

    }
}

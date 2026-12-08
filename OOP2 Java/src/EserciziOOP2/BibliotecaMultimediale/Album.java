package EserciziOOP2.BibliotecaMultimediale;

public class Album extends Media {
    private int tracce;

    public Album(String titolo, int anno, int tracce) {
        super(titolo, anno);
        this.tracce = tracce;
    }

    @Override
    public int getGiorniPrestito() {
        return 14;
    }

    @Override
    public double getPenalGiornaliera() {
        return 0.50;
    }

    @Override
    public String info() {
        return super.info() + ", " + this.tracce + " tracce.";
    }
}

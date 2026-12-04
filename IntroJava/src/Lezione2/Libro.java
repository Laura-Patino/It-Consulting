package Lezione2;

public class Libro {

    String titolo;
    String autore;
    int pagine;
    boolean inPrestito;

    public Libro(String titolo, String autore, int pagine) {
        this.titolo = titolo;
        this.autore = autore;
        this.pagine = pagine;
        this.inPrestito = false;
    }

    public Libro(String titolo, String autore) {
        this.titolo = titolo;
        this.autore = autore;
        this.pagine = 100;
    }

    public void printInfo() {
        System.out.println(titolo + " | " + autore + " | " + pagine);
    }

    public void presta() {
        this.inPrestito = true;
        System.out.println(">Libro " + this.titolo + " preso in prestito!");
    }

    public void restituisci() {
        this.inPrestito = false;
        System.out.println(">Libro " + this.titolo + " restituito!");
    }

    public String getInfo() {
        return this.titolo + ", autore: " + autore + ", pagine: "+ pagine +", in prestito: " + inPrestito;
    }
}

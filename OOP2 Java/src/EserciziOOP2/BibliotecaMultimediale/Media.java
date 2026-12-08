package EserciziOOP2.BibliotecaMultimediale;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Media {
    private String titolo;
    private int anno;
    private LocalDate scadenzaPrestito;
    private static int mediaCreati;

    //Costruttore
    public Media(String titolo, int anno) {
        this.titolo = titolo;
        this.anno = anno;
        this.scadenzaPrestito = null;
        mediaCreati++;
    }

    //getters
    public String getTitolo() { return this.titolo; }
    public int getAnno() { return this.anno; }
    public LocalDate getScadenzaPrestito() {
        //potrebbe restituire null -> aggiungere un metodo isInPrestito() che controlla null
        // altrimenti restituire un Optional<LocalDate> rende esplicito nel tipo che il valore può mancare
        return this.scadenzaPrestito;
    }
    public static int getMediaCreati() { return mediaCreati; }

    //methods
    public void presta(LocalDate oggi) {
        //presta() può chiamare getGiorniPrestito() un metodo astratto perchè non viene mai eseguito su Media "puro",
        //Media è una classe astratta, quindi ogni oggetto "reale" è Libro, Film, ecc. e ognuno ha una propria implementazione

        // Controllo futuro: controllare se il media è già in prestito
        this.scadenzaPrestito = oggi.plusDays(getGiorniPrestito());
        System.out.println(getTitolo() + " prestato. Da restituire in data: " + getScadenzaPrestito());
    }

    public void restituisci() {
        this.scadenzaPrestito = null;
    }

    public double calcolaPenale(LocalDate oggi) {
        if (this.scadenzaPrestito == null) {
            return 0;
        } else {
            long giorniDiRitardo = ChronoUnit.DAYS.between(oggi, this.scadenzaPrestito);
            //System.out.println("Ritardo di: " + giorniDiRitardo);
            //se oggi < scadenzaPrestito => res POSITIVO
            //se scadenza > oggi => result NEGATIVO
            // forse meglio between(scadenza, oggi) così restituisce direttamente i giorni di distanza positivi
            if (giorniDiRitardo >= 0) return 0;
            else {
                System.out.println("\tGiorni di ritardo: " + Math.abs(giorniDiRitardo));
                return -1 * giorniDiRitardo * getPenalGiornaliera();
            }
        }
    }

    public String info() {
        return getTitolo() + " (" + getAnno() + ")";
    }

    //metodi astratti
    public abstract int getGiorniPrestito();
    public abstract double getPenalGiornaliera();
}

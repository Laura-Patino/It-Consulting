package Lezione3;

public class Studente {
    String nome;
    int[] voti;

    public Studente(String nome, int[] voti) {
        this.nome = nome;
        this.voti = voti;
    }

    public double calcolaMedia() {
        int somma = 0;
        for (int voto : this.voti) {
            somma += voto;
        }
        return (double)somma / voti.length;
    }

    public String getGiudizio() {
        String valutazione = "";
        double media = calcolaMedia();
        if (media < 6) {
            valutazione = "Insufficiente";
        } else if (media < 7) {
            valutazione = "Sufficiente";
        } else if (media < 9) {
            valutazione = "Buono";
        } else {
            valutazione = "Ottimo";
        }
        return valutazione;
    }
}

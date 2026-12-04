package EserciziOOP2.Scuola;

import EserciziOOP2.Anagrafica.Persona;

public class Docente extends Persona {
    private String materia;

    public Docente(String nome, String cognome, String citta, String codiceFiscale, String materia) {
        super(nome, citta, cognome, codiceFiscale);
        this.materia = materia;
    }

    public String presentati() {
        return "Prof." + this.cognome; //cognome è protected in Persona
    }
}

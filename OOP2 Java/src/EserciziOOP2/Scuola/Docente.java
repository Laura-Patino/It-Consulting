package EserciziOOP2.Scuola;

import EserciziOOP2.Anagrafica.Persona;

public class Docente extends Persona {
    private String materia;

    public Docente(String nome, String cognome, String citta, String codiceFiscale, String materia) {
        super(nome, citta, cognome, codiceFiscale);
        this.materia = materia;
    }

    public String presentati() {
        return "Prof." + this.cognome + " - " + this.materia; //cognome è protected in Persona
    }

    // Es.1.7 Domanda. Perché Docente può leggere cognome ma non codiceFiscale? Come potrebbe ottenere il codice fiscale?
    // Cognome ha modificatore di accesso Protected, il che significa che le
    // sotto-classi hanno accesso a tale attributo, anche se in package diversi
    // CodiceFiscale è private, per ottenerlo usiamo il metodo pubblico getCodiceFiscale().


}

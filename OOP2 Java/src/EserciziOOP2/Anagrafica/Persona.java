package EserciziOOP2.Anagrafica;

public class Persona {
    public String nome;
    String citta; //visibilità package, non visibile al di fuori del package, nemmeno alle sotto-classi
    protected String cognome; //visibile alle sottoclassi, anche se in package differenti
    private String codiceFiscale;

    public Persona(String nome, String cognome, String citta, String codiceFiscale) {
        this.nome = nome;
        this.cognome = cognome;
        this.citta = citta;
        this.codiceFiscale = codiceFiscale;
    }

    public String getCodiceFiscale() { return this.codiceFiscale; }

    public boolean setCodiceFiscale(String cf) {
        if (cf != null && cf.trim().length() == 16) {
            this.codiceFiscale = cf.trim().toUpperCase();
            return true;
        }
        System.out.println("Codice Fiscale '" + cf + "' errato o nullo");
        return false;
    }

    public String scheda() {
        return "Nome: " + nome + " Cognome: " + cognome + " (Città: " + citta + ")";
    }
}

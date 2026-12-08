public class Automobile {
    //Membri di una classe

    //Attributi o proprietà "di istanza"
    // Modificatori di accesso: public, private, protected, package o default
    private final String marca;
    private final String modello;
    private int cilindrata;
    private String colore;
    private String targa;
    private boolean motoreAcceso;
    private Alimentazione tipoAlimentazione;
    // Attributi o proprietà di classe (condivisi tra tutti gli oggetti)
    private static int contatore;

    //Metodi costruttori
    public Automobile(String marca, String modello, int cilindrata, String colore, Alimentazione tipoAlimentazione) {
        this.marca = marca;
        this.modello = modello;
        this.cilindrata = cilindrata;
        this.colore = colore;
        this.tipoAlimentazione = tipoAlimentazione;
        contatore++;
    }

    public Automobile(String marca, String modello, int cilindrata, String colore, String targa, Alimentazione tipoAlimentazione) {
        this(marca, modello, cilindrata, colore, tipoAlimentazione);
        /*
        this.marca = marca;
        this.modello = modello;
        this.cilindrata = cilindrata;
        this.colore = colore;
        */
        this.targa = targa;
        /*
        this.tipoAlimentazione = tipoAlimentazione;
        contatore++;
        */
    }

    //Metodi di istanza
    public void info() {
        System.out.println("**** Automobile " + this.marca + " " + this.modello + " ******");
        System.out.println("Cilindrata: " + this.cilindrata);
        System.out.println("Colore: "+ this.colore);
        System.out.println("Targa: " + this.targa);
        System.out.println("Tipo alimentazione: " + this.tipoAlimentazione);
        System.out.println("Motore acceso: " + this.motoreAcceso);
        System.out.println("**********************************\n");
    }

    public void start() {
        this.motoreAcceso = true;
        System.out.println("Automobile " + this.marca + " " + this.modello + " start!");
    }

    public void stop() {
        this.motoreAcceso = false;
        System.out.println("Automobile " + this.marca + " " + this.modello + " stop!");
    }

    public void targaAuto(String targa) {
        this.targa = targa;
    }

    // Metodi di classe
    public static void conteggioAutomobileProdotte() {
        System.out.println("Numero di auto prodotte: " + contatore);
    }
}

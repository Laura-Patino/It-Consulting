/// Una classe astratta non è ISTANZIABILE, è estendibile,
/// permette di creare degli oggetti sue sotto-classi
/// es l'oggetto VEICOLO serve come rappresentazione generica di un insieme di oggetti
public abstract class Veicolo {
    // Le sottoclassi ereditano tutto ciò che NON è privato
    private String modello;
    private String marca;
    private String colore;

    public Veicolo(String marca, String modello, String colore) {
        this.marca = marca;
        this.modello = modello;
        this.colore = colore;
    }

    // Getter -> metodi che mi permettono di leggere proprietà private
    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }

    public String getColore() {
        return colore;
    }

    //public String info() { return "Veicolo -> marca = " + marca + " modello = " + modello + " colore = " + colore;}
    //Metodo utilizzato dalle sottoclassi, ma sempre overridato, non si usa la sua implementazione
    //-> Soluzione 1 con metodo astratto: le sotto-classi DEVONO implementarlo
    public abstract String info();
    //utile se le implementazioni di ogni sotto-classe è diverso,
    //se invece l'implementazione è pressoché uguale, solo con qualche aggiunta,
    //allora è meglio infoDettagli()

    //--> Soluzione 2 con metodo parziale
    public String infoDettagli() {
        //utile in caso in futuro dovrò aggiungere qualcosa, modifico in un solo punto
        return "marca = " + marca + " modello = " + modello + " colore = " + colore;
    }

    // POLIMORFISMO
    // Overloading di metodi -> crea metodi con lo stesso nome, ma con firma diversa.
    // Differisce tra: num di parametri, tipo di parametri, posizione dei parametri
    public void TestPolimorfismo() {
        System.out.println("Sono il metodo testPolimorfo");
    }

    public void TestPolimorfismo(String params) {
        System.out.println("Sono il metodo testPolimorfo con params");
    }

    public void TestPolimorfismo(int param) {
        System.out.println("Sono il metodo testPolimorfo con int");
    }

    public void TestPolimorfismo(String param1, String param2) {
        System.out.println("Sono il metodo testPolimorfo con param1 e param2");
    }
}

/***
 * Definizione di una classe
 * Funzione = definizione di un metodo al di fuori della classe,
 *      in Java non esistono per le classi, ma presenti nelle lambda expression
 * Metodi = definizione di un metodo di una classe
 */
public class Test {
    /* Una classe è un raggruppamento concettuale
    che definisce le caratteristiche condivise tra tutti gli oggetti della stessa classe
    */

    //Membri di una classe

    // Attributi o proprietà di una istanza
    // Scope globale -> ambito di viabilità globale
    String nome;
    String tipo;
    int numero;
    boolean stato = false;

    // Metodo Costruttore
    public Test(String nome, String tipo, int num) {
        System.out.println("Metodo costruttore");
        this.nome = nome;
        this.tipo = tipo;
        numero = num;
    }

    //Metodi di istanza
    public void info() {
        // Blocco di istruzioni che svolgerà il metodo
        System.out.println(nome + " | " + tipo + " | num." + numero + " Test: " + stato);
    }

    public void info(String nome) {
        //Metodo con nome uguale, ma firma diversa.
        // Stessa azione, ma in due modi differenti.
        // La firma di un metodo può differire in base a:
            // - numero di parametri
            // - tipo dei parametri
            // - posizione dei parametri
        System.out.println("nuovo nome: " + nome);
    }

    public void avviaTest() {
        System.out.println("Test: " + nome + "avviato correttamente!");
    }

    public void stopTest() {
        System.out.println("Test: " + nome + " fermato!!!");
    }

    public void testScope() {
        String locale = "Sono una variabile locale";

        {
            String blocco = "Sono una variabile di blocco";
            System.out.println(nome);
            System.out.println(blocco);
        }
        System.out.println(locale);
        System.out.println(nome);
        //System.out.println(blocco);
    }
}

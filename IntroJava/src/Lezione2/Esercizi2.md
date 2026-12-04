# Lezione 2

## Prima classe (base): 
creare la classe Libro con gli attributi String titolo, String autore, int pagine, un costruttore con tre parametri (usando this) e il metodo void printInfo()
che stampa i tre valori separati da " | ". Nel main creare due istanze e chiamare printInfo() su entrambe.

## Stato e metodi con ritorno (intermedio): 
aggiungere a Libro l'attributo boolean inPrestito = false, i metodi presta() e restituisci() che ne modificano il valore e String getInfo()
che restituisce la descrizione del libro, incluso lo stato. Nel main prestare un libro e stampare getInfo() di entrambi, poi restituire il libro e ristampare.

## Costruttori sovraccarichi (intermedio): 
aggiungere a Libro un secondo costruttore con soli titolo e autore, che imposta pagine a 100. Creare un libro con ciascun costruttore e stampare le informazioni di entrambi.

## Overloading e scope (intermedio-avanzato): 
creare la classe Calc con i metodi somma(int a, int b), somma(int a, int b, int c) e somma(double a, double b), più stampa(String s, int n)
e stampa(int n, String s), ognuno dei quali stampa i tipi dei propri parametri.

Prevedere a mano, prima di eseguire, quale metodo viene invocato da 
- somma(2, 3),
- somma(2.5, 3.5), 
- somma(1, 2, 3), 
- somma(2, 3.5), 
- stampa("x", 1)
- stampa(1, "x").

- Poi indicare quale riga del seguente metodo non compila e perché:
  ```
  public void provaScope() {
      String locale = "metodo";
      {
          String blocco = "blocco";
          System.out.println(locale + " " + blocco);
      }
      System.out.println(locale);
      System.out.println(blocco); //QUI, blocco non è visibile qui
  }
  ```

## Array (intermedio-avanzato): 
dato int[] voti = {7, 8, 6, 9, 10}; 
stampare la lunghezza, il primo e l'ultimo elemento (senza scrivere i numeri 0 e 4 a mano per l'ultimo) e la media dei cinque voti come double.
Poi: prevedere l'output di Arrays.toString(new String[3]) e di Arrays.toString(new int[3]);
infine provare ad accedere a voti[5] e leggere il messaggio dell'errore.

## Sintesi – array di oggetti (sfida): 
creare Libro[] scaffale = new Libro[2];
assegnare le due istanze dell'esercizio precedente sui libri alle posizioni 0 e 1 e, accedendo solo tramite scaffale[...],
prestare il secondo libro, stamparne le informazioni, restituirlo e stampare la lunghezza del titolo del primo libro.

}
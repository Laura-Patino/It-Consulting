package Lezione1;

public class Esercizi {
//    Livello 1 – Variabili, tipi primitivi e costanti
//    Obiettivo: dichiarare, inizializzare e stampare variabili di ogni tipo primitivo.
//            1.  Un valore per ogni tipo: dichiarare e inizializzare una variabile per ciascun tipo primitivo (boolean, char, byte, short, int, long, float, double) e stamparle con un'etichetta, ad esempio "int: " + i.
//            2.  Dichiarazione e inizializzazione separate: dichiarare int a;, assegnarle il valore 7 in un'istruzione successiva e stamparla.
//            3.  Dichiarazioni multiple: dichiarare int p, q, r;, assegnare a ciascuna un valore e stampare la loro somma.
//            4.  Costante: dichiarare final double IVA = 22.0;, stamparla, poi tentare di riassegnarle un valore e leggere il messaggio d'errore del compilatore.
//            5.  Scheda anagrafica: dichiarare String nome, int eta, double altezza, char iniziale, boolean maggiorenne e stamparli in una sola riga con la concatenazione +.
//            6.  Commenti: nel programma dell'esercizio 5 inserire un commento a riga singola, uno multi riga e uno in notazione JavaDoc.
//            7.  Domanda di comprensione: perché float f = 25.5; non compila? Correggere l'istruzione in due modi diversi (suggerimento: tipo predefinito dei letterali decimali).

//    Livello 2 – Cast e parse
//    Obiettivo: distinguere conversioni implicite, esplicite e conversioni da String.
//              1.  Cast implicito: assegnare uno short a un int e stampare il risultato; spiegare perché non serve alcun operatore di cast.
//              2.  Troncamento: dato double d = 9.99;, ottenere int i = (int) d; e stampare i. Ripetere con -9.99. Il cast arrotonda o tronca?
//              3.  Overflow: dato long l = 3000000000L;, eseguire int i = (int) l; e stampare i. Prevedere il valore prima di eseguire e spiegare il risultato.
//              4.  Conversione non ammessa: scrivere int n = true; (oppure int n = b; con boolean b), osservare l'errore e commentare l'istruzione.
//              5.  Parse da String: date le stringhe "42", "3.14" e "9000000000", convertirle con Integer.parseInt, Double.parseDouble e Long.parseLong (scegliendo il metodo corretto per ciascuna) e stampare la loro somma.
//              6.  Parse errato: eseguire Integer.parseInt("3.14") e Integer.parseInt("abc"); leggere il messaggio di NumberFormatException senza gestirlo e dire quale parte del messaggio indica il valore che ha causato l'errore.
//              7.  Estensione (facoltativa): assegnare char c = 'A'; a un int e stampare il valore ottenuto; poi eseguire il cast (char) 66 e stamparlo.

//    Livello 3 – Stringhe
//    Obiettivo: utilizzare i metodi di String visti in aula e combinarli tra loro.
//            1.  Lunghezza e trim: data String s = "  Java  ";, stampare length() prima e dopo trim() e verificare con isEmpty() se la stringa è vuota.
//            2.  Maiuscolo e minuscolo: stampare "Programmazione" interamente in maiuscolo e in minuscolo.
//            3.  Primo e ultimo carattere: con charAt stampare il primo e l'ultimo carattere di "Programmazione" (suggerimento: l'ultimo indice vale length() - 1).
//            4.  Ricerca: con indexOf stampare la posizione della prima 'g' in "Programmazione" e quella della sottostringa "xyz"; commentare il valore restituito quando il testo non è presente.
//            5.  Sostituzione: sostituire tutte le 'a' di "Banana" con '*' e stampare il risultato; verificare poi che la stringa originale non è stata modificata.
//            6.  Ripetizione: stampare una linea di 20 trattini con repeat, poi il titolo "MENU", poi di nuovo la linea.
//            7.  Equals: nel programma di esempio, st.equals("Sono una stringa!!!") restituisce false. Individuarne il motivo e modificare l'istruzione in modo che restituisca true, senza cambiare la stringa di confronto.
//            8.  Sfida: data String codice = "  ab-123  ";, ottenere "AB-123" combinando i metodi necessari in un'unica istruzione, e stampare la lunghezza del risultato.

//    Livello 4 – Operatori, resto e incrementi
//    Obiettivo: padroneggiare divisione intera, modulo, operatori di assegnamento e incremento.
//            1.  Le quattro operazioni: con int a = 17; e int b = 5; stampare somma, differenza, prodotto, quoziente intero e resto.
//            2.  Divisione intera o decimale: prevedere a mano l'output di 7 / 2, 7.0 / 2, (double) 7 / 2 e (double) (7 / 2); poi eseguire e confrontare.
//            3.  Pari o dispari: stampare il valore di n % 2 per n = 10 e per n = 7 e dedurne la regola.
//            4.  Conversione di secondi: dato int tot = 3725;, calcolare e stampare ore, minuti e secondi residui nel formato 1 h 2 min 5 s, usando solo / e %.
//            5.  Assegnamento composto: partendo da int n = 20;, applicare in sequenza += 5, -= 3, *= 2, /= 4, %= 5, stampando n dopo ogni passaggio.
//            6.  Pre e post incremento: dato int a = 5;, eseguire int b = a++; e poi int c = ++a;; prevedere e verificare i valori finali di a, b e c.
//            7.  Previsione difficile: dato int i = 5;, quale valore assume j in int j = i++ + ++i; e quale valore ha i al termine? Motivare passo per passo.
//            8.  Scambio: date int a = 3; e int b = 8;, scambiarne i valori usando una variabile temporanea e stampare il risultato.

//    Livello 5 – Lezione1.Esercizi di sintesi e Bonus Scanner
//    Obiettivo: combinare tipi, cast, parse, stringhe e operatori in problemi completi; individuare e correggere errori.
//            1.  Prezzo con IVA: dichiarare la costante final double IVA = 22.0; e double prezzo = 80.0;; calcolare e stampare il totale con IVA inclusa.
//            2.  Media dei voti: dati int v1 = 8, v2 = 7, v3 = 10;, calcolare la media in due modi: prima con sola divisione tra interi, poi con il cast corretto a double. Spiegare la differenza.
//            3.  Celsius in Fahrenheit: con int celsius = 37; applicare F = C * 9 / 5 + 32 usando solo interi e poi usando double. Quale risultato è corretto e perché?
//            4.  Numeri in formato testo: date String a = "  120  "; e String b = "  35  ";, ottenere e stampare 120 + 35 = 155 combinando trim, Integer.parseInt e concatenazione.
//            5.  Resto del cambio: dato un importo int importo = 87;, calcolare quante banconote o monete da 50, 20, 10, 5, 2 e 1 euro servono, usando / e % in cascata.
//            6.  Cifre di un numero: dato int n = 4729;, stampare migliaia, centinaia, decine e unità, poi la somma delle cifre.
//            7.  Debug: il seguente programma contiene 6 errori (di sintassi, di tipo o di logica). Individuarli, correggerli e spiegare ciascun errore.
//    public class Main {
//        public static void main(String[] args) {
//            int eta = "25";
//            float prezzo = 19.99;
//            final int SCONTO = 10;
//            SCONTO = 15;
//            String nome = 'Mario';
//            int totale = prezzo * 2;
//            System.out.println("Totale: " + totale)
//        }
//    }
//    Bonus – Scanner (dopo aver mostrato nextInt, nextDouble, nextLine)
//            • B1 – Saluto: chiedere il nome all'utente con nextLine() e stampare Ciao, <nome>!.
//            • B2 – Calcolatrice: leggere due interi e stampare somma, differenza, prodotto, quoziente intero e resto.
//            • B3 – Area del cerchio: leggere il raggio come double e stampare l'area usando una costante final double PI = 3.14;.
//            • B4 – Secondi in ore, minuti, secondi: riprendere l'esercizio 4.4 leggendo il totale da tastiera.
//            • B5 – Anagrafica: leggere nome (nextLine) ed età (nextInt) e stampare una frase completa; osservare che cosa accade invertendo l'ordine delle due letture.
//
}

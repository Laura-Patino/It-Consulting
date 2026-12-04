package Lezione1;

/***
 * Dichiarare, inizializzare e stampare variabili di ogni tipo primitivo
 */
public class Livello1 {
    static void main(String[] args) {
        /* 1. Un valore per ogni tipo (boolean, char, byte, short, int, long, float, double)
         * stamparle con un'etichetta, es. "int: " + +i
         * */
        System.out.println("----- Esercizio 1 ------");
        boolean flag = true;
        char carattere = 'a';
        byte num1 = 127;
        short num2 = 26;
        int num3 = 100;
        long num4 = 400;
        float num5 = 250;
        double num6 = 300;
        System.out.println("Boolean: " + flag);
        System.out.println("Char: " + carattere);
        System.out.println("Byte: " + num1);
        System.out.println("Short: " + num2);
        System.out.println("Int: " + num3);
        System.out.println("Long: " + num4);
        System.out.println("Float: " + num5);
        System.out.println("Double: " + num6);

        /* 2. Dichiarazione e inizializzazione separate
        *   - Dichiarare una variabile int a
        *   - Assegnarle il valore 7 e stamparla*/
        System.out.println("\n----- Esercizio 2 ------");
        int a;
        a = 7;
        System.out.println("Variabile a: " + a);

        /* 3. Dichiarazioni multiple
        *   - Dichiarare tre variabili int p, q, r
        *   - Assegnare a ciascuna un valore e stamparle*/
        System.out.println("\n----- Esercizio 3 ------");
        int p, q, r; //oppure int p = 1, q= 2, r= 3
        p = 1;
        q = 2;
        r = 3;
        System.out.println("Variabili p = " + p + ", q = " + q + ", r = "+ r);

        /* 4. Costante
         *   - Dichiarare final double IVA = 22.0
         *   - Assegnarle un altro valore -> messaggio di errore dal compilatore*/
        System.out.println("\n----- Esercizio 4 ------");
        final double IVA = 22.0;
        System.out.println("IVA: " + IVA);
        //IVA = 23.0; // Cannot assign a value to final variable 'IVA'

        /* 5 e 6. Scheda anagrafica e Commenti
        *   - Dichiarare le variabili e stamparle in UNA SOLA RIGA con concatenazione
        * Commento multi riga*/
        /***
         * commento JavaDoc
         */
        System.out.println("\n----- Esercizio 5 e 6 ------");
        String nome = "Mario"; //commento a riga singola
        int eta = 30;
        double altezza = 1.70;
        char iniziale = 'M';
        boolean maggiorenne = true;
        System.out.println("Scheda anagrafica [nome = " + nome + ", età = " + eta + ", altezza = " + altezza + ", iniziale = " + iniziale + ", maggiorenne = " + maggiorenne);

        /* 7. Riflessione
         *  perchè  float f = 25.5 non compila? Correggere in due modi diversi*/
        System.out.println("\n----- Esercizio 7 ------");
        // I numeri decimali sono considerati in Java come dei DOUBLE
        // è come assegnare un intero ad una variabile short, c'è una perdita di precisione
        float f = 25.5f; //Soluziona 1: esplicito il tipo float con f
        float d = (float)25.5; //Soluzione 2: cast esplicito


    }

}

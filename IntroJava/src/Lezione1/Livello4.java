package Lezione1;

public class Livello4 {
    /***
     * Operatori, resto e incrementi
     * Padroneggiare divisione intera, modulo,
     * operatori di assegnamento e incremento
     */

    public static void main(String[] args) {
        System.out.println("----- Esercizio 1 ------");
        int a = 17;
        int b = 15;
        System.out.println("Somma: " + (a + b));
        System.out.println("Differenza: " + (a-b));
        System.out.println("Prodotto: " + (a*b));
        System.out.println("Quoziente intero: " + (a/b));
        System.out.println("Resto: " + (a%b));

        System.out.println("\n----- Esercizio 2 ------");
        System.out.println("Divisione intera: " + (7/2));
        System.out.println("Divisione decimale: " + (7.0/2));
        System.out.println((double)7/2);
        System.out.println((double)(7/2));

        System.out.println("\n----- Esercizio 3 ------");
        //Pari o dispari: stampare il valore di n%2 per n = 10 e n= 7
        System.out.println("Modulo 2 di 10: " + 10%2);
        System.out.println("Modulo 2 di 7: " + 7%2);

        System.out.println("\n----- Esercizio 4 ------");
        // Conversione di secondi, dato dei secondi restituire le ore, minuti e secondi
        // utilizzando / e %
        int tot = 3725;
        System.out.println("3725 secondi= "+ tot / 3600 + " h " + (tot-3600)/60 + " min " + tot%60 + " s");

        System.out.println("\n----- Esercizio 5 ------");
        // Assegnamento composto
        int n = 20;
        System.out.println("Numero iniziale: "+ n);
        n += 5;
        System.out.println("+= 5: " + n);
        n-= 3;
        System.out.println("-=3: " + n);
        n *= 2;
        System.out.println("*=2: " + n);
        n /= 4;
        System.out.println("/= 4: " + n);
        n %= 5;
        System.out.println("%= 5:" + n);

        System.out.println("\n----- Esercizio 6 ------");
        // Pre e post incremento
        int num = 5;
        int post = num++; //prima assegna, poi incrementa la variabile num
        int pre = ++num; //prima incrementa num, poi assegna il suo valore a 'pre'
        System.out.println("Numero 5 - POST incremento: "+ post + " PRE incremento: " + pre);

        System.out.println("\n----- Esercizio 7 ------");
        int i = 5;
        int j = i++ + ++i; // 5 + 7
        System.out.println("Valore di i=" + i + " e j=" + j);

        System.out.println("\n----- Esercizio 8 ------");
        //Scambio i valori usando una variabile temporanea e stampa
        int c = 3;
        int d = 8;
        int temp = c;
        c = d;
        d = temp;
        System.out.println("Variabili c = " + c + " d = " + d);


    }
}

package Lezione1;

public class Livello3 {
    /***
     * Stringhe
     * Utilizzare i metodi di String e combinarli tra loro
     */
    public static void main(String[] args) {
        System.out.println("----- Esercizio 1 ------");
        // Data una stringa stampare la lunghezza prima e dopo il trim()
        // e verificare con isEmpty se la stringa è vuota
        String s = "    Java    ";
        System.out.println("Lunghezza stringa prima: " + s.length());
        String sTrim = s.trim();
        System.out.println("Lunghezza stringa dopo trim():" + sTrim.length());
        System.out.println("è vuota? " + sTrim.isEmpty());

        System.out.println("\n----- Esercizio 2 ------");
        String stringa = "Programmazione";
        System.out.println("Tutto maiuscolo: " + stringa.toUpperCase());
        System.out.println("Tutto minuscolo: " + stringa.toLowerCase());

        System.out.println("\n----- Esercizio 3 ------");
        System.out.println("Primo carattere di Programmazione: " + stringa.charAt(0));
        System.out.println("Ultimo carattere di Programmazione: " + stringa.charAt(stringa.length()-1));

        System.out.println("\n----- Esercizio 4 ------");
        System.out.println("Indice della 'g': " + stringa.indexOf("g"));
        System.out.println("Indice di 'xyz': " + stringa.indexOf("xyz")); // -1

        System.out.println("\n----- Esercizio 5 ------");
        //Sostituire tutte le 'a' di Banana con '*', stampare il risultato
        String banana = "banana";
        System.out.println(banana.replace('a', '*'));
        System.out.println("String iniziale: " + banana);

        System.out.println("\n----- Esercizio 6 ------");
        // Ripetizione: stampare una linea di 20 trattini con repeat
        //  poi il titolo MENU, poi di nuovo la linea
        System.out.println("-".repeat(20) + "MENU" + "-".repeat(20));

        System.out.println("\n----- Esercizio 7 ------");
        String testo = "sono una stringa!!!";
        System.out.println("Equals?: " + "Sono una stringa!!!".equalsIgnoreCase(testo));

        System.out.println("\n----- Esercizio 8 ------");
        // Data la stringa ottenere "AB-123" usando i metodi di String
        String codice = "  ab-123  ";
        System.out.println(codice.trim().toUpperCase());


    }
}

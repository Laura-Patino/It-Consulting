package Lezione1;

public class Livello2 {
    /***
     * Cast e parse
     * Distinguere conversioni implicite, esplicite e conversioni da String
     */
    public static void main(String[] args) {
        System.out.println("----- Esercizio 1 ------");
        short numShort = 9;
        int numInt = numShort;
        //Short occupa meno spazio di memoria rispetto all'intero
        System.out.println("Conversione implicita: " + numInt);

        System.out.println("\n----- Esercizio 2 ------");
        double d = 9.99;
        int i = (int) d;
        System.out.println("Troncamento: "+ i);
        double dNegativo = -9.99;
        int iNegativo = (int)dNegativo;
        System.out.println(iNegativo);

        System.out.println("\n----- Esercizio 3 ------");
        long l = 3000000000L;
        int intero = (int)l;
        //Long eccede il massimo valore di Int, va in overflow
        System.out.println("Overflow int: " + intero);

        System.out.println("\n----- Esercizio 4 ------\nNon è possibile convertire un bool in intero");
        //int n = true;

        System.out.println("\n----- Esercizio 5 ------");
        //Parse da String, date delle stringhe convertile in Int, Double, Long
        //stampare la somma
        String stringa1 = "42";
        String stringa2 = "3.14";
        String stringa3 = "9000000000";
        int num1 = Integer.parseInt(stringa1);
        double num2 = Double.parseDouble(stringa2);
        long num3 = Long.parseLong(stringa3);
        System.out.println("Somma di stringhe convertite: " + (num1 + num2 + num3));

        System.out.println("\n----- Esercizio 6 ------");
        // Parse errato: lanciano l'eccezione NumberFormatException
        //int num4 = Integer.parseInt("3.14");
        //int num5 = Integer.parseInt("abc");

        System.out.println("\n----- Esercizio 7 ------");
        char c = 'A';
        int num = c;
        System.out.println("Char A -> int: "+ num);
        System.out.println("Cast (char)66: " + (char)66);
    }

}

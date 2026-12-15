package Ripasso;

import java.util.Scanner;

public class ConteggioCifreNum {
    /// Contare il numero di cifre di un numero utilizzando il while
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Inserisci un numero:");
        String num = String.valueOf(sc.nextInt());
        int countCifre = 0;
        while (countCifre != num.length()) {
            countCifre++;
        }
        System.out.println("Il numero ha " + countCifre + " cifre.");
    }
}

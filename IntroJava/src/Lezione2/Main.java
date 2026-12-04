package Lezione2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Hunger games - L'alba sulla mietitura", "Suzanne Collins", 336);
        Libro libro2 = new Libro("Harry Potter e il calice di fuoco", "J.K. Rowling", 672);

        libro1.printInfo();
        libro2.printInfo();

        System.out.println("-------------Prestito libri--------------");
        libro1.presta();

        System.out.println(libro1.getInfo());
        System.out.println(libro2.getInfo());

        libro1.restituisci();

        System.out.println("-------------Secondo costruttore--------------");
        Libro libro3 = new Libro("It", "Stephen King");
        libro3.printInfo();
        libro2.printInfo();

        System.out.println("--------------Overloading e scope------------");
        Calc c = new Calc();
        c.somma(2, 3);
        c.somma(2.5, 3.5);
        c.somma(1, 2, 3);
        c.somma(2, 3.5);
        c.stampa("x", 1);
        c.stampa(1, "x");

        System.out.println("--------------Array------------");
        int[] voti = {7, 8, 6, 9, 10};
        System.out.println("Len: " + voti.length);
        System.out.println("Primo elemento: " + voti[0]); //List.of(voti).getFirst();
        System.out.println("Ultimo elemento: "+ voti[voti.length-1]);
        int somma = 0;
        for (int i = 0; i < voti.length; i++){
            somma += voti[i];
        }
        System.out.println("Media: " + somma / voti.length);
        System.out.println(Arrays.toString(new String[3])); //-> null, null, null
        System.out.println(Arrays.toString(new int[3])); //0, 0, 0
        //System.out.println("Fuori range: " + voti[5]); //.ArrayIndexOutOfBoundsException

        System.out.println("------------Array di oggetti-------------");
        Libro[] scaffale = new Libro[2];
        scaffale[0] = libro1;
        scaffale[1] = libro2;

        scaffale[1].presta();
        scaffale[1].printInfo();
        System.out.println(scaffale[1].getInfo());
        scaffale[1].restituisci();
        System.out.println("Lunghezza titolo del primo libro: "+ scaffale[0].titolo.length());
    }
}

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Ciao");
        // sout -> System.out.println();
        // serr -> System.err.println();

        //Java è un linguaggio fortemente tipizzato

        //Una variabile in Java è una locazione di memoria in grado di
        // memorizzare un dato

        // Ogni variabile occupa uno spazio di memoria necessario per
        // contenere il suo valore in base al tipo dichiarato.
        //    Se provo a inserire in int un valore double, segnala errore
        //    siccome double occuperebbe uno spazio più grande rispetto a quello
        //    assegnato a un intero. Mentre nel caso inverso (double y = 2)
        //    non segna errore, in quanto ci sta nello spazio di memoria del double
        int x = 25; // 32 bit
        double y = 25; // 64 bit
        byte z = 127;

        //Tipi di dato primitivi in JAVA
        //  boolean -> 1 bit
        //  char    -> 16 bit
        //  byte    -> 8 bit [-128, 127]
        //  short   -> 16 bit
        //  int     -> 32 bit (default) -> 4 byte
        //  long    -> 64 bit
        //  float   -> 32 bit
        //  double  -> 64 bit (default)

        int v; //Dichiarazione di una variabile
        v = 10; //Inizializzazione di una variabile
        int a, b, c; //Dichiarazione multiple di variabili
        //Definire una costante in Java, specificando che il valore non potrà cambiare
        final int NOME_COSTANTE;

        // Cast (conversione) di una variabile DI UNO STESSO TIPO (int->long)
        long nLong = 25;
        int n1Int = 25;
        int n2Int = (int)nLong; //conversione implicita
        int n3Int = (int)25.5; //conversione esplicita
        // Parse di variabili di diverso tipo
        int n4Int = Integer.parseInt("35"); //cast come prima non è possibile -> PARSING
        Long n2Long = Long.parseLong("34");

        // variabile di tipo String
        String str = "Ciao Laura";

        // Operatori unari (aggiungo e rimuovono 1) pre e post incremento/decrement
        int n = 1;
        System.out.println(n);
        n++;
        ++n;
        System.out.println(n);

        int x1 = 25;
        int x2 = x1++; //prima assegna x1 a x2, poi incrementa x1
        System.out.println(x1 + " | " + x2);
        int x3 = 25;
        int x4 = ++x3;
        System.out.println(x3 + " | " + x4);

        // Operatori Relazionali: == != < > <= >=
        // restituiscono sempre un valore booleano (true | false)
        int g = 25;
        int h = 20;
        System.out.println("25 è uguale a 20: " + (g==h));
        System.out.println("25 è diverso da 20: " + (g != h));
        System.out.println("25 è maggiore di 20: " + (g >  h));
        System.out.println("25 è minore di 20: " + (g < h));

        // Operatori logici: && -> AND  || -> OR  ! -> NOT  ^ -> XOR

        // condizione1 && condizione2 --> true & true --> true
        //                            --> true & false --> false
        //                            --> false && true --> false
        //                            --> false && false --> false

        // condizione1 || condizione2 --> true || true --> true
        //                             --> true || false --> true
        //                             --> false || true --> true
        //                             --> false || false --> false

        // condizione1 ^ condizione2 --> true ^ true --> false
        //                           --> true ^ false --> true (basta una discordanza)
        //                           --> false ^ true --> true
        //                           --> false ^ false --> false

        // Scanner -> classe usata per interagire con l'utente nel terminale
        // Creo un oggetto capace di leggere da terminale i valori inseriti da un utente
        //  System.in lette da terminale
        //  System.out stampa a terminale
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digita un numero:");
        int num = scanner.nextInt();
        System.out.println("Numero: " + num);
        // se devo richiedere dei valori puramente Interi posso usare nextInt()
        // ma nextInt() ha dei MALFUNZIONAMENTI nel caso gli altri input siano di tipo diverso
        /* Esempio
        *  int val = scanner.nextInt()
        *   String val2 = scanner.nextLine()
        *   int val3 = scanner.nextInt()
        * In fase di lettura, mi salta la lettura della String
        * Meglio utilizzare nextLine() e fare il PARSING, in caso di input di diversi tipi*/
        int num1 = Integer.parseInt(scanner.nextLine());
        int num2 = Integer.parseInt(scanner.nextLine());
        System.out.println("Somma:" + num1 + num2);

        System.out.println("__________LEZIONE 2___________");
        // Variabili -> camelCase -> prima lettera minuscola e poi maiuscola
        // Costanti -> SNAKE_CASE -> Tutto maiuscolo e ogni ulteriore parola è collegata con un underscore

        // Classi -> PascalCase -> Prima lettera maiuscole
        // Interfacce -> PascaleCase
        // Metodi -> camelCase
        // Package -> Snake_case -> Prima lettera maiuscola, tutte le altre parole collegate con _


        // Classi in Java
        // Una classe è un raggruppamento concettuale
        // che definisce le caratteristiche condivise tra tutti gli oggetti della stessa classe
        // Una classe può contenere attributi o proprietà, metodi e costruttori

        //Attributo   -> modificatore (public, static, final) tipo nome;
        //Costruttore -> [modificatore] nomeClasse(...tipoParametro nomeParametro);
        // Metodo     -> [modificatore] tipoDiRitorno nomeMetodo(...tipoParametro nome);

        Test t1 = new Test("Test numero1", "Test di sistema", 2333); //Istanza o Oggetto
        Test t2 = new Test("Test numero2", "Test di logica", 7456);

        t1.info();
        t2.info();

        t1.avviaTest();
        t1.info();
        t2.info();

        //Array in Java
        // Tipo di dato che aggrega più valori dello stesso tipo nella stessa locazione di memoria
        // Un array ha una lunghezza FISSA da definire in fase di creazione.
        // - in un array posso accedere agli elementi interni utilizzando l'indice
        // - in un array memorizziamo i valori dall'indice 0 a n-1 [0, 1, 2 ...]
        String[] arr = new String[5];
        arr[0] = "Primo valore";
        arr[3] = "Secondo valore";
        System.out.println("Indirizzo di memoria: " + arr); //stampa l'indirizzo di memoria
        System.out.println(Arrays.toString(arr));
        System.out.println(arr[3]);

        int[] nums = {3, 18, 30, 1};
        System.out.println(nums.length);
        System.out.println(Arrays.toString(nums));

        System.out.println("___________LEZIONE 3___________");
        // Algoritmi, strutture di controllo e strutture iterative
        // IF-ELSE | SWITCH | FOR | WHILE | DO-WHILE
        int numx = 9;
        if (numx > 10){
            System.out.println("Valore maggiore di 10");
            if (numx % 2 == 0) {
                System.out.println("Numero pari");
            } else {
                System.out.println("Numero dispari");
            }
        } else if (numx == 10){
            System.out.println("Valore uguale a 10");
        } else {
            System.out.println("Valore minore di 10");
        }
        System.out.println("Fine controllo");

        System.out.println("Scegli un numero da 0-5");
        int numero = Integer.parseInt(scanner.nextLine());
        switch (numero) {
            case 1:
                System.out.println("Valore selezionato: UNO");break;
            case 2:
                System.out.println("Valore selezionato: DUE");break;
            case 3:
                System.out.println("Valore selezionato: TRE");break;
            case 4:
                System.out.println("Valore selezionato: QUATTRO"); break;
            case 5:
                System.out.println("Valore selezionato: CINQUE"); break;
            default:
                System.out.println("Valore errato!");
        }

        //FOR
        System.out.println("---------------FOR------------");
        for (int j = 0; j <= 10; j++) {
            if (j % 2 == 0) {
                continue;
                // passa alla prossima iterazione, non esegue il codice sotto
            }
            if (j == 8) {
                //non arriva qui, perchè quando j=8 entra nel primo if e salta a j=9
                break;
            }
            System.out.println(j);
        }

        //WHILE verifica una condizione e ripete un blocco di istruzioni finché
        // quella condizione risulta vera.
        System.out.println("--------------WHILE------------");
        while (true) {
            System.out.println("Scegli un num da 1 a 5, oppure 0 per terminare:");
            int scelta = Integer.parseInt(scanner.nextLine());
            if (scelta == 0) {
                System.out.println("Fine esecuzione ciclo while");
                break;
            } else if (scelta > 0 && scelta <= 5) {
                System.out.println("Il valore inserito è: " + scelta);
            } else {
                System.out.println("Il valore " + scelta + "inserito è errato!");
            }
        }

        //DO-WHILE struttura iterativa simile al while, con la differenza che
        // la condizione viene inserita dopo il blocco di istruzioni
        System.out.println("-----------DO WHILE----------------");
        int contador = 0;
        do {
            System.out.println("Il valore è: " + contador);
            contador++;
        } while (contador <= 10);

        String nome;
        do {
            System.out.print("Inserisci il tuo nome: ");
            nome = scanner.nextLine();
        } while (!nome.equals("Mario"));

        // For Each serve per iterare un array
        System.out.println("--------------FOR EACH-------------");
        System.out.println("Numeri: " + Arrays.toString(nums));
        for (int ele: nums) {
            System.out.println(ele);
        }

        for (int j=0; j<nums.length; j++) {
            int ele =  nums[j];
            System.out.println(ele);
        }

        int j = 0;
        while (j < nums.length) {
            System.out.println(nums[j]);
            j++;
        }

        // LocalData
        LocalDate oggi = LocalDate.now();
        LocalDate data = LocalDate.of(2026, 11, 5);
        System.out.println(oggi);
        System.out.println(data);
        System.out.println(oggi.getYear());
        System.out.println(oggi.getMonth()); //-->ENUM Mese
        System.out.println(oggi.getDayOfMonth());
        System.out.println(oggi.getMonthValue()); //--> int mese
        System.out.println(oggi.plusDays(7));
        System.out.println(oggi.minusDays(7));
        System.out.println(oggi.plusMonths(7));
        System.out.println(oggi.plusYears(1));


    }
}

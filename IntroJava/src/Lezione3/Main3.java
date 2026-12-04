package Lezione3;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("-----------BLOCCO 1------------");
        System.out.println("1. Segno e parità(if-else annidati)\nInserire un intero:");
        int num = Integer.parseInt(sc.nextLine());
        if (num > 0) {
            System.out.print("Numero positivo");
            if (num % 2 == 0) {
                System.out.println(" pari.");
            } else {
                System.out.println(" dispari.");
            }
        } else if (num < 0) {
            System.out.print("Numero negativo");
            if (num % 2 == 0) {
                System.out.println(" pari.");
            } else {
                System.out.println(" dispari.");
            }
        } else {
            System.out.println("Zero");
        }

        System.out.println("\n2. Giudizio\nInserire un voto da 0 a 30");
        int voto = Integer.parseInt(sc.nextLine());
        if (voto >= 0 && voto < 18) {
            System.out.println("Insufficiente");
        } else if (voto >= 18 && voto <= 23) {
            System.out.println("Sufficiente");
        } else if (voto >= 24 && voto <= 27) {
            System.out.println("Buono");
        } else if (voto >= 28 && voto <= 30) {
            System.out.println("Ottimo");
        } else {
            System.out.println("Voto non valido");
        }

        System.out.println("\n3. Calcolatrice (switch)\nInserire il primo numero double:");
        double num1 = Double.parseDouble(sc.nextLine());
        System.out.println("Inserire il secondo numero double:");
        double num2 = Double.parseDouble(sc.nextLine());
        System.out.println("Quale operazione eseguire? [+, -, *, /]");
        char operatore = sc.nextLine().charAt(0);
        switch (operatore) {
            case '+':
                System.out.println("Somma = " + (num1 + num2));
                break;
            case '-':
                System.out.println("Differenza = " + (num1 - num2));
                break;
            case '*':
                System.out.println("Prodotto = " + num1 * num2);
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Divisione = " + num1 / num2);
                } else {
                    System.out.println("Il divisore è 0");
                }
                break;
            default:
                System.out.println("Operatore non valido");
        }

        System.out.println("-----------BLOCCO 2------------");
        System.out.println("\n4. Tabellina\nInserire un numero per comporre la tabellina:");
        int num3 = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= 10; i++){
            System.out.println(num3 + " x " + i + " = " + (num3 * i));
        }
        System.out.println("Variante Tabellina. Stampa solo le righe con risultato PARI");
        for (int i = 1; i <= 10; i++){
            int risultato = num3 * i;
            if (risultato % 2 != 0) continue;
            System.out.println(num3 + " x " + i + " = " + (num3 * i));
        }

        System.out.println("\n5. Somma e fattoriale\nInserire un numero intero:");
        int n = Integer.parseInt(sc.nextLine());
        //con 20 ok, con 21 (fattoriale=-4249290049419214848) fuori range del Long
        int somma = 0;
        long fattoriale = 1;
        for (int i = 1; i <= n; i++){
            somma += i;
            fattoriale *= i;
        }
        System.out.println("Somma = " + somma);
        System.out.println("Fattoriale = " + fattoriale);

        System.out.println("\n6. Triangolo di asterischi\nInserire un numero intero:");
        int altezza = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= altezza; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print('*');
            }
            System.out.println();
        }

        System.out.println("\n7.Previsione");
        for (int j = 0; j < 10; j ++) {
            if (j % 2 == 0) { continue; }
            if (j == 7) { break; }
            System.out.println(j);
        }

        System.out.println("-----------BLOCCO 3------------");
        final int SEGRETO = 42;
        int numeroTentativi = 0;
        while (true) {
            System.out.println("\n8. Indovina il numero segreto: ");
            int tentativo = Integer.parseInt(sc.nextLine());
            numeroTentativi++;
            if (tentativo > SEGRETO) {
                System.out.println("Troppo alto");
            } else if (tentativo < SEGRETO) {
                System.out.println("Troppo basso");
            } else {
                System.out.println("Indovinato!");
                break;
            }
        }
        System.out.println("Numero di tentativi: " + numeroTentativi);

        System.out.println("\n9. Validazione dell'input");
        int eta = 0;
        do {
            System.out.println("Inserire l'età");
            eta = Integer.parseInt(sc.nextLine());
        } while (eta < 0 || eta > 120);

        int contatore = 3;
        final String PASSWORD = "java2026";
        while (true) {
            if (contatore == 0) {
                System.out.println("Accesso bloccato.");
            }

            System.out.println("Validare la password: ");
            String tentativo = sc.nextLine();

            if (tentativo.equals(PASSWORD)) {
                System.out.println("Accesso consentito!");
                break;
            }
            contatore--;
        }

        System.out.println("\n10. Menu a console");
        while (true) {
            System.out.println("1) Saluta" +
                    "\n2) Data odierna" +
                    "\n3) Data tra 30 giorni" +
                    "\n0) Esci"
            );
            int scelta = Integer.parseInt(sc.nextLine());
            if (scelta == 0) break;

            switch (scelta) {
                case 1:
                    System.out.println("Come ti chiami?");
                    String nome = sc.nextLine();
                    System.out.println("Ciao " + nome.toUpperCase());
                    break;
                case 2:
                    LocalDate dataOdierna = LocalDate.now();
                    System.out.println(dataOdierna);
                    break;
                case 3:
                    System.out.println(LocalDate.now().plusDays(30));
                    break;
                default:
                    System.out.println("Scelta errata.");
            }
        }

        System.out.println("-----------BLOCCO 4------------");
        System.out.println("11. Statistiche voti {28, 18, 30, 25, 22, 27}");
        int[] voti = {28, 18, 30, 25, 22, 27};
        int sommatoria = 0;
        int minimo = Integer.MAX_VALUE;
        int massimo = Integer.MIN_VALUE;
        for (int valutazione : voti) {
            sommatoria += valutazione;
            if (valutazione > massimo) {
                massimo = valutazione;
            }
            if (valutazione < minimo) {
                minimo = valutazione;
            }
        }
        System.out.println("Somma = " + sommatoria);
        System.out.println("Media = " + sommatoria/ (double) voti.length);
        System.out.println("Minimo = " + minimo);
        System.out.println("Massimo = " + massimo);

        System.out.println("\n12. Ricerca {5, 9, 3, 5, 7, 5}\nInserisci un numero da trovare:");
        int[] dati = {5, 9, 3, 5, 7, 5};
        int occorrenze = 0;
        int primoIndice = -1;

        int num4 = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < dati.length; i++) {
            if (num4 == dati[i]) {
                occorrenze++;
                if (primoIndice == -1) {
                    System.out.println("Indice prima occorrenza: " + i);
                    primoIndice = i;
                }
            }
        }
        System.out.println("Il numero " + num4 + " compare "+ occorrenze + " volte.");

        System.out.println("\n13. Inversione");
        int[] datiInverso = new int[dati.length];
        for (int i = dati.length-1; i >= 0; i--) {
            System.out.println(dati[i]);
            datiInverso[dati.length-1-i] = dati[i];
        }
        System.out.println(Arrays.toString(datiInverso));

        System.out.println("\n14. Stringhe e cicli\nScrivi una frase:");
        String frase = sc.nextLine().toLowerCase();
        int vocali = 0;
        for (int i = 0; i < frase.length(); i++) {
            char carattere = frase.charAt(i);
            if (carattere == 'a' || carattere == 'e' || carattere == 'i' || carattere == 'o' || carattere == 'u') {
                vocali++;
            }
        }
        System.out.println("Ci sono " + vocali + " vocali.");
        System.out.println("Inserire una parola per scoprire se è palindroma:");
        String parola = sc.nextLine();
        boolean isPalindroma = true;
        for (int i = 0; i < parola.length()/2; i++) {
            if (parola.charAt(i) != parola.charAt(parola.length()-1-i)) {
                isPalindroma = false;
            }
        }
        if (isPalindroma) {
            System.out.println("è palindroma");
        } else {
            System.out.println("Non è palindroma");
        }

        System.out.println("-----------BLOCCO 5------------\n15. Classe Studente");
        Studente[] studenti = {
                new Studente("Anna", new int[]{8, 7, 9}),
                new Studente("Luca", new int[]{5, 6, 5}),
                new Studente("Sara", new int[]{10, 9, 9})
        };

        String studenteMeritevole = "";
        double mediaPiuAlta = 0.0;
        for (Studente alunno : studenti) {
            double media = alunno.calcolaMedia();
            System.out.println(alunno.nome + " con media " + media + " e giudizio: " + alunno.getGiudizio());
            if (media > mediaPiuAlta) {
                mediaPiuAlta = media;
                studenteMeritevole = alunno.nome;
            }
        }
        System.out.println("Studente meritevole: " + studenteMeritevole);

        System.out.println("\n16. Voti da tastiera:\nInserire 10 numeri oppure per terminare -1");
        int[] altriVoti = new int[10];
        int count = 0;
        int sum = 0;
        while (count < 10) {
            int num5 = Integer.parseInt(sc.nextLine());
            if (num5 == -1) {
                break;
            }
            if (num5 < 0 || num5 > 10) {
                continue;
            }
            altriVoti[count] = num5;
            sum += num5;
            count++;
        }
        System.out.println("Sono stati inseriti "+ count + " voti. " +
                "\n Media = " + (double)sum / count);
    }
}

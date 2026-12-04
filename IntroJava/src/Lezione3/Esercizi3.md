# Esercizi 3

## Blocco 1 - if-else e switch
1. Segno e parità: leggere un intero e stampare se è positivo, negativo o zero;
se diverso da zero, indicare anche se è pari o diapri (if-else annidati). Provare con 8, -3 e 0.
2. Giudizio: leggere un voto da 0 a 30 e stampare Insufficiente (sotto 18), Sufficiente (18-23), 
Buono (24-27), Ottimo (28-30); per valori fuori intervallo stampare Voto non valido.
3. Calcolatrice con switch: leggere due numeri double e un operatore come String (+,-,/,*)
ricavare il carattere con CharAt(0) e usare uno switch per eseguire l'operazione.
Nel caso '/' controllare con un if che il divisore non sia zero; Nel default stampare Operatore non valido.

## Blocco 2 - for
4. Tabellina: leggere un numero e stamparne la tabellina da 1 a 10 nel formato 7 x 1 = 7.
Variante: stampare solo le righe con risultato pari, usando continue.
5. Somma e fattoriale: leggere n e calcolare con un for la somma dei numeri da 1 a n,
e il fattoriale di n in una variabile long. Provare con n = 20 e con n =21 e spiegare il risultato.
6. (Facoltativo) Triangolo di asterischi: dato n, stampare un triangolo di altezza n 
Alla riga 'i' compaiono 'i' asterischi. Prima con due for annidati, poi con un repeat.
7. Prevedere l'output: senza eseguire, dire cosa stampa il ciclo seguente e se l'istruzione break viene mai eseguita.
    Poi modificare una sola condizione in modo che stampi 1 3 5 e termini per effetto del break;
    Infine, spiegare perchè il ciclo`for(int j=0; j<0; j++)` del listato di lezione non stampa nulla.
    **--> non stampa nulla perchè la condizione di j < 0 non è mai vera**.
    ```
    for (int j = 0; j < 10; j ++) {
         if (j % 2 == 0) { continue; }
         if (j == 6) { break; } 
         //NON arriva al break perchè quando j=6, passa nel primo if e continua alla prossima iterazione
         System.out.println(j);
   }
   ```
## Blocco 3 – while e do-while
8.  Indovina il numero: dichiarare la costante final int SEGRETO = 42; e, con un while, chiedere numeri all'utente
finché non indovina; dopo ogni tentativo stampare Troppo alto o Troppo basso;
alla fine stampare il numero di tentativi.
9.  Validazione dell'input: con un do-while chiedere un'età ripetendo la domanda finché il valore
non è compreso tra 0 e 120. Poi, con un while e un contatore, chiedere una password (java2026)
 concedendo al massimo 3 tentativi, e stampare Accesso consentito oppure Accesso bloccato.
10.  Menu a console: con un ciclo while mostrare il menu 1) Saluta  2) Data odierna  3) Data tra 30 giorni  0) Esci.
 L'opzione 1 chiede il nome e lo stampa in maiuscolo; la 2 stampa LocalDate.now();
 la 3 stampa LocalDate.now().plusDays(30); la 0 termina il programma;
ogni altro valore stampa un messaggio d'errore.
Usare uno switch per le opzioni e prestare attenzione a come terminare il ciclo
(suggerimento: un break dentro lo switch esce dallo switch, non dal ciclo).

## Blocco 4 – Array e stringhe
11.  Statistiche: dato int[] voti = {28, 18, 30, 25, 22, 27}; calcolare somma, media (come double),
massimo e minimo, usando un ciclo for-each.
12.  Ricerca: dato int[] dati = {5, 9, 3, 5, 7, 5};, leggere un valore e stampare l'indice della prima occorrenza
(-1 se assente) e quante volte compare. Provare con 5, 9 e 4.
13.  (Facoltativo) Inversione: stampare dati in ordine inverso con un for decrescente; poi creare un nuovo array
con gli stessi elementi in ordine inverso e stamparlo con Arrays.toString.
14.  Stringhe e cicli: leggere una frase e contare le vocali (usare toLowerCase, charAt e un for);
poi leggere una parola e stabilire se è palindroma confrontando charAt(i)
con charAt(length() - 1 - i) solo per la prima metà della parola.
Provare con Corso di Java, anna, radar e java.

## Blocco 5 – Sintesi: classi, array e cicli
15.  Classe Studente: creare la classe con gli attributi String nome e int[] voti, un costruttore a due parametri,
il metodo double calcolaMedia() (con for-each) e il metodo String getGiudizio()
che restituisce Insufficiente (media sotto 6), Sufficiente (sotto 7), Buono (sotto 9), Ottimo altrimenti.
Nel main creare un array di tre studenti (Anna: 8, 7, 9; Luca: 5, 6, 5; Sara: 10, 9, 9),
stampare per ciascuno nome, media e giudizio, e individuare lo studente con la media più alta.
16.  (Facoltativo, sfida) Voti da tastiera: dichiarare int[] voti = new int[10]; e un contatore.
Con un while, leggere voti da 0 a 10 finché l'utente inserisce -1 oppure l'array è pieno;
ignorare i valori non validi. Alla fine stampare quanti voti sono stati inseriti e la loro media,
calcolata solo sulle posizioni effettivamente riempite.

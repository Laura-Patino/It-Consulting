# Esercizio 1 – Conto corrente: incapsulamento e membri static
Creare la classe *ContoCorrente* con attributi private String titolare e private double saldo.
1) Scrivere due costruttori: uno con il solo titolare (saldo iniziale 0) e uno con titolare e saldoIniziale; se il saldo iniziale è negativo, impostare 0.
2) Non prevedere alcun setter per saldo; aggiungere solo il getter double getSaldo().
3) Aggiungere boolean deposita(double importo), che accetta solo importi maggiori di zero e restituisce true se l'operazione è riuscita, false altrimenti.
4) Definire la costante di classe private static final double COMMISSIONE_PRELIEVO = 0.50; 
e scrivere boolean preleva(double importo): l'importo deve essere positivo
e il saldo deve coprire importo + COMMISSIONE_PRELIEVO; in caso di successo si sottrae l'intero totale.
5) Aggiungere un contatore private static int contiAperti, incrementato dai costruttori, e il metodo statico static int getContiAperti().
6) Scrivere boolean trasferisci(ContoCorrente destinazione, double importo), che preleva dal conto corrente corrente (con commissione) e deposita sul conto di destinazione, restituendo false se il prelievo non riesce.
7) Nel main creare un conto Rossi con saldo 100 e un conto Bianchi senza saldo iniziale.
Eseguire su Rossi, in ordine: deposita(50), preleva(30), preleva(200), deposita(-5),
poi trasferisci(Bianchi, 50), stampando ogni esito e i saldi finali.
8) Domanda di comprensione: perché saldo è private e non esiste un setter?
Quali problemi si potrebbero verificare se fosse public?

# Esercizio 2 – Gestione ticket: enum, switch e array
Definire in file separati gli enum Priorita (BASSA, MEDIA, ALTA, CRITICA) e Stato (APERTO, IN_LAVORAZIONE, CHIUSO).
1) Creare la classe Ticket con attributi private int id, String titolo, Priorita priorita e Stato stato.
Lo stato iniziale è APERTO.
2) L'id non viene passato al costruttore: si assegna in automatico con un contatore
private static int prossimoId = 1;, incrementato a ogni creazione (this.id = prossimoId++;).
Aggiungere il metodo statico static int getTicketCreati().
3) Scrivere boolean avanzaStato(), che con uno switch fa passare lo stato da APERTO a IN_LAVORAZIONE
e da IN_LAVORAZIONE a CHIUSO, restituendo true; se il ticket è già CHIUSO restituisce false.
4) Scrivere int getTempoRispostaOre() che, con uno switch sulla priorità, restituisce 2 ore per CRITICA,
8 per ALTA, 24 per MEDIA, 72 per BASSA.
5) Aggiungere i getter necessari (getId, getTitolo, getPriorita, getStato).
6) Nel main creare un array di cinque ticket: Stampante ferma (BASSA), Server down (CRITICA),
Email lente (MEDIA), VPN non funziona (ALTA), Password dimenticata (BASSA).
Far avanzare di un passo il ticket Server down e di tre passi VPN non funziona, stampando l'esito dell'ultima chiamata.
7) Con un ciclo for-each contare quanti ticket sono in ciascuno stato e individuare, tra quelli non CHIUSO, il ticket con la priorità più alta
(suggerimento: confrontare i valori restituiti da ordinal()).
Stampare il suo titolo e il tempo di risposta previsto.

# Esercizio 3 – Abbonamenti palestra: LocalDate e static
Definire l'enum TipoAbbonamento (MENSILE, TRIMESTRALE, ANNUALE).
1) Creare la classe Abbonamento con attributi private String iscritto, TipoAbbonamento tipo
e LocalDate dataInizio, un costruttore a tre parametri e il contatore private static int totale
con il getter statico getTotale().
2) Scrivere int getMesi() che, con uno switch, restituisce 12 per ANNUALE, 3 per TRIMESTRALE, 1 per MENSILE.
3) Scrivere LocalDate getDataScadenza(), che aggiunge alla data di inizio il numero di mesi dell'abbonamento (plusMonths).
4) Scrivere boolean isScaduto(LocalDate oggi) (la scadenza è precedente a oggi)
e long giorniRimanenti(LocalDate oggi), che restituisce 0 se l'abbonamento è scaduto,
altrimenti i giorni fra oggi e la scadenza (suggerimento: ChronoUnit.DAYS.between(oggi, scadenza)).
5) Scrivere void rinnova(LocalDate oggi): se l'abbonamento è scaduto, la nuova data di inizio è oggi;
altrimenti è la data di scadenza attuale (il rinnovo parte senza interruzioni).
6) Nel main, con oggi = 02/12/2026, creare quattro abbonamenti: Mario (ANNUALE, 15/01/2026),
Anna (TRIMESTRALE, 20/08/2026), Luca (MENSILE, 25/11/2026), Sara (MENSILE, 31/10/2026).
Con un ciclo stampare per ciascuno scadenza, stato (scaduto o no) e giorni rimanenti.
7) Rinnovare Anna e Luca e stampare le nuove scadenze, poi Abbonamento.getTotale().
8) Domanda di comprensione: perché getDataScadenza() calcola la data ogni volta invece di memorizzarla in un attributo?
Quale vantaggio e quale rischio comporta memorizzarla?

# Esercizio 4 – Magazzino: Prodotto
Definire l'enum Categoria (ALIMENTARI, ELETTRONICA, ABBIGLIAMENTO, CASA).
1) Creare la classe Prodotto con attributi private String nome, double prezzo, int quantita, Categoria categoria.
Scrivere due costruttori: uno con nome, prezzo, categoria (quantità iniziale 0)
e uno che aggiunge anche la quantita (se negativa, impostare 0).
2) Aggiungere la costante private static final int SOGLIA_RIORDINO = 5; e il contatore
private static int prodottiCreati, incrementato dai costruttori,
con il getter statico getProdottiCreati().
3) Aggiungere i getter getNome(), getPrezzo(), getQuantita(). Non prevedere setter per quantita.
4) Scrivere boolean rifornisci(int q), che accetta solo quantità positive, e boolean vendi(int q),
che richiede q positiva e non superiore alla quantità disponibile;
entrambi restituiscono l'esito dell'operazione.
5) Scrivere boolean daRiordinare(), vera se la quantità è inferiore a SOGLIA_RIORDINO,
e double getValoreMagazzino() (quantità per prezzo).
6) Scrivere double getPrezzoScontato() con uno switch sulla categoria: sconto del 10% per ELETTRONICA,
20% per ABBIGLIAMENTO, 5% per ALIMENTARI, nessuno sconto negli altri casi.
7) Nel main creare un array di cinque prodotti: Pane (ALIMENTARI, 1,50, quantità 40),
Cuffie (ELETTRONICA, 80,00, 12), Giacca (ABBIGLIAMENTO, 100,00, 6), Lampada (CASA, 25,00, 3),
Latte (ALIMENTARI, 1,20, 20).
Eseguire in ordine, stampando ogni esito: vendi(10) sulle Cuffie, vendi(5)
sulle Cuffie, rifornisci(0) sulla Lampada, rifornisci(4) sulla Giacca, vendi(36) sul Pane.
8) Con un ciclo for-each calcolare e stampare il valore totale del magazzino,
l'elenco dei prodotti da riordinare e il prodotto con il prezzo più alto tra quelli
con quantità maggiore di zero (attenzione al caso in cui la variabile
del prodotto migliore sia ancora null).
Stampare infine Prodotto.getProdottiCreati().
9) Domanda di comprensione: perché non è stato previsto un setter per quantita?
Quali metodi permettono di modificarla e quali regole applicano?

# Esercizio 5 – Hotel: Prenotazione
Definire l'enum TipoCamera (SINGOLA, DOPPIA, SUITE).
1) Creare la classe Prenotazione con attributi private String cliente, TipoCamera tipo,
LocalDate dataArrivo, int notti, boolean annullata (inizialmente false).
Scrivere due costruttori: uno con tutti i dati e uno senza notti (una notte).
2) Definire la costante private static final double TASSA_SOGGIORNO_NOTTE = 1.50;
e il contatore private static int prenotazioniEffettuate con il getter statico getPrenotazioniEffettuate().
3) Scrivere double getPrezzoNotte() con uno switch: 150,00 per SUITE, 90,00 per DOPPIA, 60,00 per SINGOLA.
4) Scrivere LocalDate getDataPartenza() (arrivo più numero di notti, con plusDays)
e double getCostoTotale(), pari a notti * (prezzo della notte + tassa di soggiorno).
5) Scrivere boolean annulla(LocalDate oggi): l'annullamento è consentito solo se
la prenotazione non è già annullata e mancano almeno 2 giorni all'arrivo
(suggerimento: oggi.plusDays(2).isAfter(dataArrivo) indica che non è più possibile annullare).
Se consentito, imposta annullata a true e restituisce true, altrimenti false.
6) Scrivere boolean sovrappone(Prenotazione altra), che restituisce true solo se nessuna delle
due prenotazioni è annullata, le camere sono dello stesso tipo e i periodi si intersecano.
Due periodi si intersecano quando l'arrivo di ciascuno precede la partenza dell'altro (isBefore).
7) Nel main, con oggi = 03/12/2026, creare un array di quattro prenotazioni:
Rossi (DOPPIA, arrivo 20/12/2026, 3 notti), Bianchi (DOPPIA, 22/12/2026, 2 notti),
Verdi (SUITE, 22/12/2026, 2 notti), Neri (SINGOLA, 04/12/2026, una notte, con il costruttore senza notti).
Stampare per ciascuna cliente, data di partenza e costo totale.
8) Con due cicli for annidati (la coppia i, j con j > i) stampare tutte le coppie di prenotazioni che si sovrappongono.
9) Provare annulla(oggi) su Neri, poi due volte su Rossi, poi ripetere il controllo di sovrapposizione
tra Rossi e Bianchi. Infine calcolare con un for-each l'incasso complessivo delle sole prenotazioni
non annullate e stampare Prenotazione.getPrenotazioniEffettuate().
10) Domanda di comprensione: perché il confronto tra i tipi di camera può essere scritto con != e non con equals?
In quale caso non andrebbe bene lo stesso confronto?
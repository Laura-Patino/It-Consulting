# Esercizio 1 – Incapsulamento e modificatori di accesso
1) Creare il package anagrafica con la classe Persona, avente gli attributi `public String nome`,
`String citta` (accesso di default), `protected String cognome`, `private String codiceFiscale`, e un costruttore a quattro parametri.
2) Aggiungere `String getCodiceFiscale()`; `boolean setCodiceFiscale(String cf)`, che accetta il valore
solo se non è null e, dopo `trim()`, è lungo 16 caratteri (lo memorizza in maiuscolo e restituisce true,
altrimenti restituisce false); `String scheda()`, che restituisce nome cognome (citta).
3) Creare il package scuola con la `classe Docente extends Persona`: attributo `private String materia`,
costruttore che richiama super(...) e metodo `String presentati()` che restituisce:

    Prof. <\cognome> - <\materia> leggendo direttamente l'attributo cognome.
4) Nel Main (package di default, con gli import necessari) creare una Persona e provare, una per volta,
le letture p.nome, p.citta, p.cognome, p.codiceFiscale. Annotare quali compilano, leggere i messaggi del compilatore e commentare le righe errate.
5) Stampare `p.scheda()`, poi l'esito di `setCodiceFiscale("abc")` e di `setCodiceFiscale(" rssmra80a01l117y ")` e infine `getCodiceFiscale()`.
6) Costruire una tabella con i quattro modificatori (public, protected, default, private) e,
per ciascuno, indicare se l'accesso è consentito dalla stessa classe, da una classe dello stesso package, da una sottoclasse di un altro package, da una qualsiasi altra classe.
7) Domanda: perché Docente può leggere cognome ma non codiceFiscale? Come potrebbe ottenere il codice fiscale?

# Esercizio 2 – Ereditarietà
1) Creare la classe Dipendente con attributi `private String nome` e `private double stipendioBase`, un costruttore, i getter, il metodo `double calcolaStipendio()` 
(restituisce lo stipendio base) e
`String info()` che restituisce Dipendente <\nome> | stipendio: <\stipendio>.
2) Creare `Impiegato extends Dipendente` con `private int oreStraordinario` e la costante `private static final double TARIFFA_STRAORDINARIO = 12.0;`. Ridefinire `calcolaStipendio()`
usando `super.calcolaStipendio()` più le ore di straordinario pagate alla tariffa, e ridefinire `info()` indicando anche le ore.
3) Creare `Dirigente extends Dipendente` con `private double bonus`; `calcolaStipendio()` aggiunge il bonus allo stipendio base; `info()` indica anche il bonus.
4) Nel main creare un array Dipendente[] con: un Dipendente generico (Luca, 1500),
un Impiegato (Anna, 1600, 10 ore), un Dirigente (Marco, 3000, bonus 500), un Impiegato (Sara, 1700, 0 ore).
Con un for-each stampare info() di ciascuno, calcolare il costo totale degli stipendi e individuare il dipendente più pagato.
5) Domande: perché nelle sottoclassi si usa `getNome()` e non nome? Che errore segnala il compilatore se Impiegato non richiama super(...) nel costruttore e perché?

# Esercizio 3 – Astrazione
1) Creare la classe `abstract Figura` con `private String nome`, un costruttore, `getNome()`,
i metodi astratti `double area()` e `double perimetro()` e il metodo concreto `String descrizione()` che 
restituisce <\nome> | area: <\area> | perimetro: <\perimetro> richiamando i due metodi astratti.
2) Creare `Rettangolo extends Figura` con base e altezza (costruttore con nome, base, altezza)
e implementare `area()` e `perimetro()`.
3) Creare `Quadrato extends Rettangolo` con un costruttore a un solo parametro (lato) che richiama super("Quadrato", lato, lato), senza ridefinire nessun metodo.
4) Creare `Cerchio extends Figura` con raggio e la costante private static final double PI = 3.14; implementando area() e perimetro().
5) Nel main provare a scrivere new Figura("x") e leggere il messaggio del compilatore; poi commentare la riga.
6) Creare un array Figura[] con: Rettangolo 3 × 4, Cerchio di raggio 2, Quadrato di lato 5, Cerchio di raggio 1. 
Stampare `descrizione()` di ciascuna figura, calcolare l'area totale, individuare la figura di area massima, contare i cerchi con instanceof e stampare getClass().getSimpleName() della terza figura.
7) Domande: quale vantaggio offre un metodo concreto (descrizione()) che richiama metodi astratti?
Perché Quadrato non deve ridefinire area()?

# Esercizio 4 – Polimorfismo: overriding, overloading e cast
1) Creare la classe abstract Animale con private String nome, un costruttore, `getNome()`,
il metodo astratto String verso() e il metodo concreto String presentazione() che restituisce
Sono <\nome> e faccio: <\verso>.
2) Aggiungere tre versioni sovraccaricate di nutri: nutri(String cibo), nutri(String cibo, int grammi)
e nutri(int grammi, String cibo); ognuna stampa il proprio tipo di firma e cosa mangia l'animale.
3) Creare Cane (verso Bau, metodo String riportaPalla()), Gatto (verso Miao, metodo String fareLeFusa())
e Uccello (verso Cip, metodo String vola()). In Gatto ridefinire presentazione() usando super.presentazione()
e aggiungendo (e faccio le fusa).
4) Nel main creare un array Animale[] con: Cane Rex, Gatto Tom, Uccello Tweety, Cane Fido, Gatto Luna.
Con un for-each stampare presentazione() di ciascuno e, con instanceof e cast, chiamare anche
il metodo specifico (riportaPalla, fareLeFusa, vola).
5) Chiamare nutri("croccantini") sul primo animale, nutri("pesce", 50) sul secondo e nutri(30, "semi") sul terzo.
Prevedere a mano quale versione viene eseguita; poi spiegare perché nutri(50, 30) e nutri("pesce", "50") non compilano.
6) Domande: perché Animale a = new Cane("Rex"); a.riportaPalla(); non compila?
Cosa succede eseguendo Gatto g = (Gatto) animali[0]; (dove animali[0] è un Cane)?
Qual è la differenza tra overriding (tra classi) e overloading (nella stessa classe)? 

# Esercizio 5 – Sintesi: biblioteca multimediale
Abbinare astrazione, ereditarietà, polimorfismo, static, LocalDate e array.
1) Creare la classe abstract Media con private String titolo, private int anno,
private LocalDate scadenzaPrestito (inizialmente null), un costruttore a due parametri,
i getter e il contatore private static int mediaCreati con il getter statico getMediaCreati().
2) Dichiarare in Media i metodi astratti int getGiorniPrestito() e double getPenaleGiornaliera().
3) Scrivere in Media i metodi concreti: void presta(LocalDate oggi) (imposta la scadenza aggiungendo
a oggi i giorni di prestito del tipo di media), void restituisci() (riporta la scadenza a null),
double calcolaPenale(LocalDate oggi) (0 se non c'è prestito o se non è scaduto; altrimenti giorni
di ritardo per penale giornaliera; suggerimento: ChronoUnit.DAYS.between), e String info() che restituisce titolo (anno).
4) Creare le sottoclassi: Libro (attributi autore, pagine; 30 giorni di prestito; penale 0,25 €/giorno),
Film (attributo durataMinuti; 7 giorni; penale 1,00 €/giorno), Album (attributo tracce; 14 giorni;
penale 0,50 €/giorno). In ciascuna ridefinire info() richiamando super.info() e aggiungendo i dati specifici.
5) Nel main creare un array Media[] con: Libro Il nome della rosa (1980, Eco, 512 pagine),
Film Il Padrino (1972, 175 minuti), Album Kind of Blue (1959, 5 tracce), Libro Dispense Java (2026, Rossi, 150 pagine).
Prestare tutti il 01/11/2026.
6) Con oggi = 04/12/2026 stampare, per ogni elemento, info(), data di scadenza e penale;
calcolare la penale totale. Poi restituire l'album e verificare che la sua penale sia 0.
7) Contare quanti elementi sono libri, film o album (con instanceof) e stampare Media.getMediaCreati().
8) Domande: perché presta può chiamare getGiorniPrestito() pur essendo astratto in Media?
Quale ruolo ha il valore null in scadenzaPrestito? Come si aggiungerebbe un nuovo tipo di media
(ad esempio Rivista) senza modificare le classi esistenti?

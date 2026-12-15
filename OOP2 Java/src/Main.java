import EserciziOOP2.*;
import EserciziOOP2.Anagrafica.Persona;
import EserciziOOP2.BibliotecaMultimediale.Album;
import EserciziOOP2.BibliotecaMultimediale.Film;
import EserciziOOP2.BibliotecaMultimediale.Libro;
import EserciziOOP2.BibliotecaMultimediale.Media;
import EserciziOOP2.Dipendente.Dipendente;
import EserciziOOP2.Dipendente.Dirigente;
import EserciziOOP2.Dipendente.Impiegato;
import TestModificatori.Test;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        //TEORIA

        //In linguaggio OOP si poggia su 4 concetti fondamentali
        // - incapsulamento
        // - ereditarietà (ereditare dei metodi parziali e completarli/estenderli)
        // - polimorfismo (ereditare i metodi e modificarli nelle sottoclassi,
        //          presenza di più metodi co lo stesso nome, ma con firma differente)
        // - astrazione (classi troppo generiche per rappresentare un oggetto CONCETRO,
        //          le possiamo definire come classi ASTRATTE)

        //INCAPSULAMENTO
        // Modificatori di accesso: public, private, protected, package o default

        // TEST MODIFICATORI
        Test t = new Test("public", "package", "protected", "private");
        System.out.println("Public: " + t.var1);
        //ha visibilità ovunque, ma all'interno del package che la ha definita
        // fuori dal package è come se avesse visibilità privata
        System.out.println("Package " /*+ t.var2*/);
        // Protected si accede in una variabile in una classe in cui l'ho definita e in tutte le sotto classi,
        //anche se si  trovano in package differenti. Main non è una sotto classe di SuperTest
        System.out.println("Protected " /*+ t.var3*/);
        //Privato non è mai accessibile al di fuori della classe di definizione
        System.out.println("Private " /*+ t.var4*/);

        // EREDITARIETà
        // vantaggi: scrivere meno codice, ereditare attributi e comportamenti,
        // modifica in un solo punto comune, immagazzinare oggetti diversi dentro una collezione di tipo della classe padre.

        // L'oggetto VEICOLO serve come rappresentazione generica di un insieme di oggetti
        //Veicolo veicolo = new Veicolo(); NON ha senso creare un oggetto concreto Veicolo
        Automobile a1 = new Automobile("Fiat", "Panda", "Bianco", 4);
        Moto m1 = new Moto("Honda", "Hornet", "Rosso", 1);
        Camper c1 = new Camper("ciao", "hello", "Nero", 3);
        Veicolo[] veicoli = {a1, m1, c1};

        Veicolo vi = a1; //Tipo apparente = Veicolo, Tipo Concreto = Automobile
        System.out.println(vi.getClass().getName()); //getClass() return il tipo concreto

        System.out.println("------------------------------");
        for (Veicolo v : veicoli) {
            System.out.println(v.infoDettagli());
        }
        System.out.println("\n---------------ESERCIZI---------------");

        // SOLUZIONE ESERCIZI
        System.out.println("\tEs. 1.4/d");
        Persona p1 = new Persona("Laura", "Patino", "Milano", "PTNLLS98R55F200Z");
        System.out.println("Nome: " + p1.nome);
        //System.out.println("Cognome: " + p1.cognome); //protected visibile alle sotto-classi ovunque si trovino
        //System.out.println("Città: " + p1.citta); //package visibile solo all'interno del package di definizione
        //System.out.println("CF: " + p1.codiceFiscale); //private visibile solo all'interno della classe

        System.out.println("\tEs. 1.5/e");
        System.out.println("Anagrafica: " + p1.scheda());
        if (p1.setCodiceFiscale("abc")) {
            System.out.println("Modifica CF completata!");
        }
        if (p1.setCodiceFiscale(" rssmra80a01l117y")) System.out.println("Modifica CF completata!");
        else System.out.println("Impossibile modificare il CF");
        System.out.println(p1.getCodiceFiscale());

        /* Es. 1.6 costruire una tabella con i 4 modificatori e per ciascuno indicare se l'accesso è consentito:
         - dalla stessa classe,
         - da una classe dello stesso package,
         - da una sottoclasse di un altro package,
         - da una qualsiasi altra classe

         _________________|stessa classe| == package |sotto-classe != package |altre classi|
         public           |     si      |     si     |            si          |     si     |
         protected        |     si      |     si     |            si          |     NO     |
         package (default)|     si      |     si     |            NO          |     NO     |
         private          |     si      |     NO     |            NO          |     NO     |
         -----------------------------------------------------------------------------------
         */

        System.out.println("\tEs. 2.4/d");
        Dipendente[] dipendenti = {
                new Dipendente("Luca", 1500),
                new Impiegato("Anna", 1600, 10),
                new Dirigente("Marco", 3000, 500),
                new Impiegato("Sara", 1700, 0)
        };

        double totaleStipendi = 0;
        Dipendente dipendentePiuPagato = dipendenti[0];

        for (Dipendente d : dipendenti) {
            System.out.println(d.info());

            double stipendioNetto = d.calcolaStipendio();
            System.out.println("> Stipendio Netto: " + stipendioNetto);
            totaleStipendi += stipendioNetto;

            if (dipendentePiuPagato.calcolaStipendio() < stipendioNetto) {
                dipendentePiuPagato = d;
            }
        }
        System.out.println("Dipendente più pagato: " + dipendentePiuPagato.getNome());

        // Es.3.5/e
        //Figura f = new Figura("z"); //classe astratta -> non istanziabile
        System.out.println("\tEs. 3.6/f");
        Figura[] figure = {
                new Rettangolo("Rettangolo", 3, 4),
                new Cerchio("Cerchio", 2),
                new Quadrato(5),
                new Cerchio("Cerchio", 1)
        };

        Figura figuraConAreaMaggiore = figure[0];
        double areaTotale = 0;
        int countCerchi = 0;
        for (Figura f : figure) {
            System.out.println(f.descrizione());
            double area = f.area();
            areaTotale += area;
            if (area > figuraConAreaMaggiore.area()) {
                figuraConAreaMaggiore = f;
            }
            if (f instanceof Cerchio) {
                countCerchi++;
            }
        }
        System.out.println("Totale area: "+ areaTotale);
        System.out.println("Figura con area maggiore: " + figuraConAreaMaggiore.getNome() +
                " con area = " + figuraConAreaMaggiore.area());
        System.out.println("Cerchi creati: " + countCerchi);
        System.out.println("getClass().getSimpleName() della terza figura: " + figure[2].getClass().getSimpleName());

        System.out.println("\tEs. 4.4/d");
        Animale[] animali = {
                new Cane("Rex"),
                new Gatto("Tom"),
                new Uccello("Tweety"),
                new Cane("Fido"),
                new Gatto("Luna")
        };
        for (Animale a : animali) {
            System.out.println(a.presentazione());
//            switch (a) {
//                case Cane c: c.riportaPalla(); break;
//                case Gatto g: g.fareLeFusa(); break;
//                case Uccello u: u.vola(); break;
//                default:
//                    System.out.println("Animale non riconosciuto");
//            }
            /*if (a instanceof Cane) {
                Cane c = (Cane)a; //oppure a instanceof Cane c
                c.riportaPalla();
            }*/
            switch (a) {
                case Cane cane -> System.out.println(cane.riportaPalla());
                case Gatto gatto -> System.out.println(gatto.fareLeFusa());
                case Uccello uccello -> System.out.println(uccello.vola());
                default -> System.out.println("Animale non riconosciuto");
            }
        }

        //ES 4.e
        System.out.println("\tEs. 4.5/e");
        System.out.println(
            animali[0].nutri("croccantini") + "\n" +
            animali[1].nutri("pesce", 50) + "\n" +
            animali[2].nutri(30, "semi")
        );
        //animali[2].nutri(50, 30); //signature inesistenti
        //animali[2].nutri("pesce", "50");

        // Es 4.f
        /* Cosa succede se eseguo:
            Gatto g = (Gatto) animali[0];
        animali[0] è un Cane, questo creerebbe un ClassCastException

        Differenza tra overriding (tra classi) e overloading (nella stessa classe)?
            overloading = stesso nome di un metodo, ma con parametri diversi (per numero, tipo o ordine).
            Il compilatore sceglie quale chiamare in base agli argomenti passati, in fase di compilazione.
            overriding = stessa firma di un meto della super classe, ma implementazione nuova nella sottoclasse.
            La sotto-classe ridefinire un metodo ereditato per cambiarne il comportamento.
         */

        System.out.println("\tEs. 5.5/e");
        Media[] medias = {
                new Libro("Il nome della rosa", 1980, "Eco", 512),
                new Film("Il padrino", 1972, 175),
                new Album("Kind of Blue", 1959, 5),
                new Libro("Dispense Java", 2026, "Rossi", 150)
        };
        LocalDate giornoPrestito = LocalDate.of(2026, 11, 1);
        medias[0].presta(giornoPrestito);
        medias[1].presta(giornoPrestito);
        medias[2].presta(giornoPrestito);
        medias[3].presta(giornoPrestito);

        System.out.println("\tEs. 5.6/f e 5.7/g");
        LocalDate oggi = LocalDate.of(2026, 12, 4);
        double totPenale = 0;
        int countLibri = 0;
        int countFilm = 0;
        int countAlbum = 0;

        for (Media m : medias) {
            System.out.println(m.info());
            double penale = m.calcolaPenale(oggi);
            System.out.println("\tScadenza: " + m.getScadenzaPrestito() +
                    "\n\tPenale ("+ m.getPenalGiornaliera() +" x giorno): " + penale + " euro.");
            totPenale += penale;

            if (m instanceof Album) {
                countAlbum++;
                if (penale == 0) {
                    System.out.println("\t> Non hai nessuna penale per l'Album!");
                } else {
                    System.out.println("\t> Hai una penale per l'Album.");
                }
            } else if (m instanceof Libro) {
                countLibri++;
            } else if (m instanceof Film) {
                countFilm++;
            } else {
                System.out.println("Media non riconosciuto");
            }
        }
        System.out.println();
        System.out.println("Totale penale da pagare: " + totPenale);
        System.out.println("Totale media creati: " + Media.getMediaCreati());
        System.out.println("Album: " + countAlbum);
        System.out.println("Film: " + countFilm);
        System.out.println("Libri: " + countLibri);

    }

}

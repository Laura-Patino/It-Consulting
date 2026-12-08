package esercizi.Esercizio2;

public class Main {
    public static void main(String[] args) {
        // f.1) creare un array di cinque ticket
        Ticket[] tickets = new Ticket[5];
        tickets[0] = new Ticket("stampante ferma", Priorita.BASSA);
        tickets[1] = new Ticket("Server down", Priorita.CRITICA);
        tickets[2] = new Ticket("Email lente", Priorita.MEDIA);
        tickets[3] = new Ticket("VPN non funziona", Priorita.ALTA);
        tickets[4] = new Ticket("Password dimenticata", Priorita.BASSA);

        //f.2) far avanzare di un passo il ticket Server down e di tre passi VPN
        System.out.println(tickets[1].getTitolo());
        tickets[1].avanzaStato();

        System.out.println(tickets[3].getTitolo());
        tickets[3].avanzaStato();
        tickets[3].avanzaStato();
        tickets[3].avanzaStato();

        //g) con un ciclo for-each contare quanti ticket sono in ciascuno stato
        // e individuare, tra quelli non CHIUSO, IL TICKER CON LA PRIORITà PIù ALTA
        // stampare il suo titolo e il tempo di risposta previsto
        // Suggerimento: confrontare i valori restituiti da ordinal()
        int countStatoAPERTO = 0;
        int countStatoIN_Lavorazione = 0;
        int countStatoCHIUSO = 0;
        Ticket ticketConPrioritaMaggiore = null;

        for (Ticket ticket : tickets) {
            if (ticket.getStato().equals(Stato.APERTO)) {
                countStatoAPERTO++;
            } else if (ticket.getStato().equals(Stato.IN_LAVORAZIONE)) {
                countStatoIN_Lavorazione++;
            } else if (ticket.getStato().equals(Stato.CHIUSO)){
                countStatoCHIUSO++;
            } else {
                System.out.println("Il ticket non corrisponde a nessuno stato");
            }

            if (!ticket.getStato().equals(Stato.CHIUSO)){
                if (ticketConPrioritaMaggiore == null) ticketConPrioritaMaggiore = ticket;
                else {
                    //ENUM.ordinal() restituisce la posizione del ENUM cercato
                    if (ticket.getPriorita().ordinal() > ticketConPrioritaMaggiore.getPriorita().ordinal()) {
                        ticketConPrioritaMaggiore = ticket;
                    }
                }
            }
        }

        System.out.println("Gestione tickets:");
        System.out.println("Stato APERTO: "+ countStatoAPERTO);
        System.out.println("Stato IN LAVORAZIONE: "+ countStatoIN_Lavorazione);
        System.out.println("Stato CHIUSO: "+ countStatoCHIUSO);
        System.out.println("Ticket più urgente: " + ticketConPrioritaMaggiore.getTitolo() + " Stato: " + ticketConPrioritaMaggiore.getStato() +
                " tempo di risposta previsto: " + ticketConPrioritaMaggiore.getTempoRispostaOre() + " ore.");

    }
}

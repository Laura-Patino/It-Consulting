package Ripasso.OOP.EcommercePay;

public class Checkout {

    public void processaOrdine(MetodoPagamento metodo, double importo, String emailCliente) {
        System.out.println("*** Operazione con \"" + metodo.getNomeMetodo() + "\" di " + importo + " euro ***");
        boolean esito = metodo.paga(importo);
        if (!esito) {
            System.out.println("Pagamento fallito!");
        } else {
            System.out.println("Operazione di pagamento avvenuta con successo!");
            if (metodo instanceof Notificabile) {
                System.out.println("Stampa ricevuta...");
                ((Notificabile) metodo).inviaRicevuta(emailCliente, importo);
            }
        }

    }

    public void processaRimborso(MetodoPagamento m, double importo) {
        if (m instanceof Rimborsabile rim) {
            rim.rimborsa(importo);
            System.out.printf("Rimborso di %.2f completato! %n", importo);
        } else
            System.out.println("Rimborso non supportato per il metodo di pagamento " + m.getNomeMetodo());
    }
}

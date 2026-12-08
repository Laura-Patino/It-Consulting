package esercizi.Esercizio1;

public class ContoCorrente {
    // attributi
    private String titolare;
    private double saldo;
    private static final double COMMISSIONE_PRELIEVO = 0.50;
    private static int contiAperti;

    //costruttori
    public ContoCorrente(String titolare) {
        this.titolare = titolare;
        this.saldo = 0;
        contiAperti++;
    }

    public ContoCorrente(String titolare, double saldoIniziale) {
        this.titolare = titolare;
        if (saldoIniziale < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoIniziale;
        }
        contiAperti++;
    }

    //setter e getter
    public double getSaldo() {
        return this.saldo;
    }

    public boolean deposita(double importo) {
        if (importo < 0) {
            System.out.println("Importo negativo. Errore deposito!");
            return false;
        }
        this.saldo += importo;
        System.out.println("Importo "+ importo + " depositato nel conto corrente");
        return true;
    }

    public boolean preleva(double importo) {
        if (importo < 0) {
            System.out.println("Importo " + importo +" negativo. Errore prelievo!");
            return false;
        } else if (this.saldo < (importo + COMMISSIONE_PRELIEVO)) {
            System.out.println("Saldo insufficiente. Saldo = " + this.getSaldo() + ". Importo da prelevare = " + (importo + COMMISSIONE_PRELIEVO));
            return false;
        } else {
            this.saldo -= importo + COMMISSIONE_PRELIEVO;
            System.out.println("Prelievo di " + importo + " + Commissione di " + COMMISSIONE_PRELIEVO);
            return true;
        }
    }

    public static int getContiAperti() {
        return contiAperti;
    }

    public boolean trasferisci(ContoCorrente destinazione, double importo) {
        System.out.println("Trasferimento in corso...");
        return preleva(importo) && destinazione.deposita(importo);
    }

}

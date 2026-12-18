package Ripasso.OOP.EcommercePay;

public interface Notificabile {

    ///  stampa una ricevuta sintetica
    void inviaRicevuta(String destinatario, double importo);
}

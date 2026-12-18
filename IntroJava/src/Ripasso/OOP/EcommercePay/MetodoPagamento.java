package Ripasso.OOP.EcommercePay;

public interface MetodoPagamento {

    /// Esegue il pagamento e restituisce true se va a buon fine
    boolean paga(double importo);

    /// Restituisce il nome leggibile del metodo es."Carta di credito"
    String getNomeMetodo();
}

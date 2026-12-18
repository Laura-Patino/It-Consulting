package Ripasso.OOP.EcommercePay;

public interface Rimborsabile {

    /// Tenta il rimborso e restituisce true, se possibile.
    boolean rimborsa(double importo);
}

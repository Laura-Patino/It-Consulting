package Ripasso.OOP.SmartHome;

/// Rappresenta i dispositivi di cui si può modulare l'intensità
/// es. Luminosità o temperatura
public interface Regolabile {
    ///  Imposta un valore intero
    void impostaLivello(int livello);

    /// Restituisce il livello attuale
    int getLivello();
}

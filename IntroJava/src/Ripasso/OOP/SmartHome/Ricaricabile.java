package Ripasso.OOP.SmartHome;

/// Rappresenta i dispositivi alimentati a batteria
public interface Ricaricabile {
    ///  Return un valore da 0 a 100
    int getPercentualeBatteria();

    /// Riporta la batteria al 100%
    void ricarica();
}

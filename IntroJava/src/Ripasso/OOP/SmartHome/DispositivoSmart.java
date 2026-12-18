package Ripasso.OOP.SmartHome;

public interface DispositivoSmart {
    /// Restituisce il nome identificativo del dispositivo es. Lampadina Salotto
    String getNome();

    /// Imposta lo stato su acceso
    void accendi();

    /// Imposta lo stato su spento
    void spegni();

    /// Return true se il dispositivo è attualmente acceso
    boolean isAcceso();

    default String getStatoFormattato() {
        if (isAcceso()) return "[" + getNome() + "] -> ACCESO";
        else return "[" + getNome() + "] -> SPENTO";
    }
}

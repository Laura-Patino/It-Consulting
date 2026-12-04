public class Camper extends Veicolo {

    public int numLetti;

    public Camper(String marca, String modello, String colore, int numLetti) {
        super(marca, modello, colore);
        this.numLetti = numLetti;
    }

    public int getNumLetti() { return numLetti; }

    @Override
    public String info() {
        return "Camper -> marca = " + this.getMarca() +
                " modello = " + this.getModello() +
                " colore = " + this.getColore() +
                " num letti = " + numLetti;
    }

    @Override
    public String infoDettagli() { //Richiamo l'implementazione di Veicolo
        return "Camper -> " + super.infoDettagli() +
                " Num. Letti = " + numLetti;
    }
}

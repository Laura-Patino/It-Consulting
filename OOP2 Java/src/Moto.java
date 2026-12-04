public class Moto extends  Veicolo {

    public int numPosti;

    public Moto(String marca, String modello, String colore, int numPosti) {
        super(marca, modello, colore);
        this.numPosti = numPosti;
    }

    public int getNumPosti() { return this.numPosti; }

    @Override
    public String info() {
        return "Moto -> marca = " + this.getMarca() +
                " modello = " + this.getModello() +
                " colore = " + this.getColore() +
                " num posti = " + numPosti;
    }

    @Override
    public String infoDettagli() { //Richiamo l'implementazione di Veicolo
        return "Moto -> " + super.infoDettagli() +
                " Num. Posti = " + numPosti;
    }
}

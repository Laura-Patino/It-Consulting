public class Automobile extends Veicolo {

    public int numPorte;


    public Automobile(String marca, String modello, String colore, int numPorte) {
        //this.marca = //accesso privato in Veicolo
        super(marca, modello, colore);
        this.numPorte = numPorte;
    }

    public int getNumPorte() {
        return numPorte;
    }

    @Override
    public String info() { //Implementazione metodo astratto di Veicolo
        return "Automobile -> marca = " + this.getMarca() +
                " modello = " + this.getModello() +
                " colore = " + this.getColore() +
                " num porte = " + numPorte;
    }

    @Override
    public String infoDettagli() { //Richiamo l'implementazione di Veicolo
        return "Automobile -> " + super.infoDettagli() +
                " Num. Porte = " + numPorte;
    }
}

package Ripasso.OOP.EcommercePay;

public class CartaDiCredito implements MetodoPagamento, Rimborsabile, Notificabile{
    private int numeroMascherato;
    private double plafondDisponibile;
    private double ultimoImportoPagato;

    public CartaDiCredito(int numeroMascherato, double plafondDisponibile, double ultimoImportoPagato) {
        this.numeroMascherato = numeroMascherato;
        this.plafondDisponibile = plafondDisponibile;
        this.ultimoImportoPagato = ultimoImportoPagato;
    }

    @Override
    public boolean paga(double importo) {
        if (importo > 0 && importo <= this.plafondDisponibile) {
            this.plafondDisponibile -= importo;
            return true;
        }
        return false;
    }

    @Override
    public String getNomeMetodo() {
        return this.getClass().getName();
    }

    @Override
    public void inviaRicevuta(String destinatario, double importo) {
        System.out.println("Fondi disponibili: " + this.plafondDisponibile + " | Ultimo importo pagato: " + this.ultimoImportoPagato);
    }

    @Override
    public boolean rimborsa(double importo) {
        if (importo < ultimoImportoPagato) {
            this.plafondDisponibile -= importo;
            return true;
        }
        return false;
    }
}

package Ripasso.OOP.EcommercePay;

public class BonificoBancario implements MetodoPagamento{

    private String iban;
    private String intestatario;

    public BonificoBancario(String iban, String intestatario) {
        this.iban = iban;
        this.intestatario = intestatario;
    }

    @Override
    public boolean paga(double importo) {
        if (importo > 0) {
            System.out.println("In attesa di verifica pagamento Bonifico Bancario");
            return true;
        }
        return false;
    }

    @Override
    public String getNomeMetodo() {
        return this.getClass().getName();
    }

    public String rimborsabile(double importo) {
        return "In attesa di verifica.";
    }
}

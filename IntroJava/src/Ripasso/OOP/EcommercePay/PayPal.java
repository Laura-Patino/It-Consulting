package Ripasso.OOP.EcommercePay;

public class PayPal implements MetodoPagamento, Rimborsabile{
    private String email;
    private double saldo;
    private static final double COMMISSIONE_FISSA = 0.50;

    public PayPal(String email, double saldo) {
        this.email = email;
        this.saldo = saldo;
    }

    @Override
    public boolean paga(double importo) {
        double importoTot = importo + COMMISSIONE_FISSA;
        if (importoTot > 0 && importoTot <= saldo) {
            this.saldo -= importoTot;
            return true;
        }
        System.out.println("importo non corretto");
        return false;
    }

    @Override
    public String getNomeMetodo() {
        return this.getClass().getName();
    }

    @Override
    public boolean rimborsa(double importo) {
        if (importo > 0) {
            this.saldo += importo;
            return true;
        }
        return false;
    }
}

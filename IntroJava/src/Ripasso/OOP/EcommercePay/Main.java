package Ripasso.OOP.EcommercePay;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Checkout checkout = new Checkout();
        String email = "clienteprova@io.it";

        List<MetodoPagamento> metodi = new ArrayList<>(List.of(
                new CartaDiCredito(12366655, 500, 130),
                new BonificoBancario("IT4567891523", "Luigi Bianchi"),
                new PayPal("mario@gmail.com", 20)
        ));

        System.out.println("Metodi di pagamento disponibili: ");
        for (MetodoPagamento m: metodi) {
            System.out.println(" - " + m.getNomeMetodo());
        }

        System.out.println("\n=== 1) Carta: pagamento + rimborsi ===");
        checkout.processaOrdine(metodi.getFirst(), 100, email);
        checkout.processaRimborso(metodi.getFirst(), 30);
        checkout.processaRimborso(metodi.getFirst(), 70);
        checkout.processaRimborso(metodi.getFirst(), 10);

        System.out.println("\n=== 2) PayPal: saldo insufficiente (commissione) ===");
        checkout.processaOrdine(metodi.get(2), 19.80,  email);

        System.out.println("\n=== 3) Bonifico: non rimborsabile ===");
        checkout.processaOrdine(metodi.get(1), 250.00, email);
        checkout.processaRimborso(metodi.get(1), 250);

    }
}

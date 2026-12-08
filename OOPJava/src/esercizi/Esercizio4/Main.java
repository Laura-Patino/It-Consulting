package esercizi.Esercizio4;

public class Main {

    public static void main(String[] args) {
        // Creare un array di cinque prodotti
        Prodotto[] prodotti = {
                new Prodotto("Pane", 1.50, 40, Categoria.ALIMENTARI),
                new Prodotto("Cuffie", 80.00, 12, Categoria.ELETTRONICA),
                new Prodotto("Giacca", 100.00, 6, Categoria.ABBIGLIAMENTO),
                new Prodotto("Lampada", 25.00, 3, Categoria.CASA),
                new Prodotto("Latte", 1.20, 20, Categoria.ALIMENTARI)
        };
        // Eseguire in ordine e stampare ogni esito: vendi(10) su Cuffie, vendi(5) su Cuffie,
        // rifornisci(0) su Lampada, rifornisci(4) su Giacca, vendi(36) su Pane
        if (prodotti[1].vendi(10)) System.out.println("Vendita completata. Nuova quantità: " + prodotti[1].getQuantita());
        else System.out.println("Vendita non conclusa");
        if (prodotti[1].vendi(5)) System.out.println("Vendita completata. Nuovo quantità: " + prodotti[1].getQuantita());
        else System.out.println("Vendita di "+ prodotti[1].getNome() + " non conclusa.");

        if (prodotti[3].rifornisci(0)) System.out.println("Rifornimento di " + prodotti[3].getNome() + " concluso");
        else System.out.println("Non è stato possibile rifornire il prodotto Lampada");
        prodotti[2].rifornisci(4);
        System.out.println(prodotti[2].getNome() + " quantità: " + prodotti[2].getQuantita());
        prodotti[0].vendi(36);
        System.out.println(prodotti[0].getNome() + " quantità: " + prodotti[0].getQuantita());

        //Con un ciclo for-each calcolare e stampare il valore totale del magazzino,
        // l'elenco dei prodotti da riordinare e il prodotto con il prezzo più alto
        // Stampare infine Prodotto.getProdottiCreati()
        double valoreMagazzino = 0;
        Prodotto prodottoPiuCostoso = prodotti[0];

        for (Prodotto p : prodotti) {
            valoreMagazzino += p.getValoreMagazzino();
            if (p.daRiordinare()) {
                System.out.println("Da riordinare: " + p.getNome());
            }
            if (p.getPrezzo() > prodottoPiuCostoso.getPrezzo()) {
                prodottoPiuCostoso = p;
            }
        }
        System.out.println("Valore magazzino = " + valoreMagazzino);
        System.out.println("Prodotto col prezzo più alto: " + prodottoPiuCostoso.getNome());
        System.out.println("Totale prodotti creati =  " + Prodotto.getProdottiCreati());
    }
}

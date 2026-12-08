package esercizi.Esercizio1;

public class Main {
    public static void main(String[] args) {
        //  ESERCIZIO 1
        ContoCorrente ccRossi = new ContoCorrente("Mario Rossi", 100);
        System.out.println("Il conto corrente di Mario Rossi ha saldo " + ccRossi.getSaldo());

        ContoCorrente ccBianchi = new ContoCorrente("Antonio Bianchi");
        System.out.println("Il conto corrente di Antonio Bianchi ha saldo " + ccBianchi.getSaldo());

        ccRossi.deposita(50);
        ccRossi.preleva(30);
        ccRossi.preleva(200);
        ccRossi.deposita(-5);
        ccRossi.trasferisci(ccBianchi, 50);

        System.out.println("Conto corrente di Mario Rossi ha un saldo di " + ccRossi.getSaldo());
        System.out.println("Conto corrente di Antonio Bianchi ha un saldo di " + ccBianchi.getSaldo());

        // ESERCIZIO 2

    }
}

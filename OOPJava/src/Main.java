public class Main {
    public static void main(String[] args) {
        Automobile a1 = new Automobile("Fiat", "Panda", 1000, "Bianca", Alimentazione.BENZINA);
        a1.targaAuto("AB4589");
        a1.start();
        a1.info();

        Automobile a2 = new Automobile("Audi", "Clio", 1200, "Rossa", "FG2783", Alimentazione.GPL);
        a2.info();

        Automobile a3 = new Automobile("Renault", "Twingo", 100, "Verde", "CCO988", Alimentazione.ELETTRICO);
        a3.info();

        Automobile.conteggioAutomobileProdotte();
    }
}

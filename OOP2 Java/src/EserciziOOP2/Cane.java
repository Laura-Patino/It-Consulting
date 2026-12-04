package EserciziOOP2;

public class Cane extends Animale {
    public Cane(String nome) {
        super(nome);
    }

    @Override
    public String verso() {
        return "Bau";
    }

    public String riportaPalla() {
        return "...Palla riportata!";
    }
}

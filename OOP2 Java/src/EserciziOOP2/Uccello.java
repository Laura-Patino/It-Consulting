package EserciziOOP2;

public class Uccello extends Animale{
    public Uccello(String nome) {
        super(nome);
    }

    @Override
    public String verso() {
        return "Cip";
    }

    public String vola() {
        return "...Sta volando";
    }
}

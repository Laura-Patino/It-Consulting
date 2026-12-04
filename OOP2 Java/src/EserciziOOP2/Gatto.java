package EserciziOOP2;

public class Gatto extends Animale{
    public Gatto(String nome) {
        super(nome);
    }

    @Override
    public String verso() {
        return "Miao";
    }

    @Override
    public String presentazione() {
        return super.presentazione() + " e faccio le fusa.";
    }

    public String fareLeFusa() {
        return "...Prr";
    }
}

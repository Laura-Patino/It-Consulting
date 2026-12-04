package EserciziOOP2;

public abstract class Animale {
    private String nome;

    public Animale(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract String verso();

    public String presentazione() {
        return "Sono "+ this.nome + " e faccio: " + this.verso();
    }

    public String nutri(String cibo) {
        return "nutri(String cibo) -> " + cibo;
    }

    public String nutri(String cibo, int grammi) {
        return "nutri(String cibo, int grammi) -> " + cibo + " | " + grammi;
    }

    public String nutri(int grammi, String cibo) {
        return "nutri(int grammi, String cibo) -> " + grammi + " | " + cibo;
    }

}

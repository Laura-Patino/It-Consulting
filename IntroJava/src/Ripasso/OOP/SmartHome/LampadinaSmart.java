package Ripasso.OOP.SmartHome;

public class LampadinaSmart implements DispositivoSmart, Regolabile{
    private String nome;
    private boolean accesa;
    private int luminosita;

    public LampadinaSmart(String nome, boolean accesa, int luminosita) {
        this.nome = nome;
        this.accesa = accesa;
        this.luminosita = luminosita;
    }

    @Override
    public String getNome() {
        return "Lampadina Smart";
    }

    @Override
    public void accendi() {
        this.accesa = true;
    }

    @Override
    public void spegni() {
        this.accesa = false;
    }

    @Override
    public boolean isAcceso() {
        return false;
    }

    @Override
    public void impostaLivello(int livello) {
        if (livello >= 0 && livello <= 100) {
            this.luminosita = livello;
            accendi();
        }
    }

    @Override
    public int getLivello() {
        return this.luminosita;
    }
}

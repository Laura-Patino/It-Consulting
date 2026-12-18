package Ripasso.OOP.SmartHome;

public class Termostato implements DispositivoSmart, Regolabile {
    private String nome;
    private boolean acceso;
    private int temperatura;

    public Termostato(String nome, boolean acceso) {
        this.nome = nome;
        this.acceso = acceso;
    }

    public Termostato(String nome, boolean acceso, int temperatura) {
        this(nome, acceso);
        this.temperatura = temperatura;
    }

    @Override
    public String getNome() {
        return "Termostato";
    }

    @Override
    public void accendi() {
        this.acceso = true;
    }

    @Override
    public void spegni() {
        this.acceso = false;
    }

    @Override
    public boolean isAcceso() {
        return this.acceso;
    }

    @Override
    public void impostaLivello(int livello) {
        if (livello >= 15 && livello <= 30) {
            this.temperatura = livello;
        } else {
            System.out.println("Temperatura non adeguata!");
        }
    }

    @Override
    public int getLivello() {
        return 0;
    }
}

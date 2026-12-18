package Ripasso.OOP.SmartHome;

public class RobotAspirapolvere implements DispositivoSmart, Ricaricabile{
    private String nome;
    private boolean acceso;
    private int batteria;

    public RobotAspirapolvere(String nome, boolean acceso, int batteria) {
        this.nome = nome;
        this.acceso = acceso;
        this.batteria = batteria;
    }

    @Override
    public String getNome() {
        return "Robot aspirapolvere";
    }

    @Override
    public void accendi() {
        if (batteria >= 15) {
            System.out.println("Dispositivo in accensione...Accesso.");
            this.acceso = true;
            this.batteria -= 10; //ad ogni accensione la batteria si riduce di 10%
        } else {
            System.out.println("Batteria scarica");
        }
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
    public int getPercentualeBatteria() {
        return this.batteria;
    }

    @Override
    public void ricarica() {
        this.batteria = 100;
    }
}

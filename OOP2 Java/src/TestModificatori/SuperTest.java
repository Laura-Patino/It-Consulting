package TestModificatori;

public class SuperTest {
    public String var1;
    String var2;
    protected String var3;
    private String var4;

    public SuperTest(String var1, String var2, String var3, String var4) {
        this.var1 = var1;
        this.var2 = var2;
        this.var3 = var3;
        this.var4 = var4;
    }

    public void  testModificatoriAccesso() {
        System.out.println("Public " + var1);
        System.out.println("Package " + var2);
        System.out.println("Protected " + var3);
        System.out.println("Private " + var4);
    }
}

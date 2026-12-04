package TestModificatori;

public class Test extends SuperTest {

    public Test(String var1, String var2, String var3, String var4) {
        super(var1, var2, var3, var4);
    }

    public void testModificatoriDiAccesso() {
        System.out.println("Public: " + var1);
        System.out.println("Package " + var2);
        System.out.println("Protected " + var3);
        System.out.println("Private " /*+ var4 NON VISIBILE*/);
    }
}

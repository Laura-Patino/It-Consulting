import TestModificatori.SuperTest;

public class CopyOfTest extends SuperTest {

    public CopyOfTest(String var1, String var2, String var3, String var4) {
        super(var1, var2, var3, var4);
    }

    public void testModificatoriDiAccesso() {
        System.out.println("Public: " + var1);
        // Protected si accede in una variabile in una classe in cui l'ho definita e in tutte le sotto-classi,
        //anche se si  trovano in package differenti.
        // Main non è una sotto-classe di SuperTest, quindi non può visualizzarla

        //System.out.println("Package " + var2);
        System.out.println("Protected " + var3);
        System.out.println("Private " /*+ var4 NON VISIBILE*/);
    }
}

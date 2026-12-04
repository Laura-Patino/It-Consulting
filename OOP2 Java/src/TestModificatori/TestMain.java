package TestModificatori;

public class TestMain {

    public static void main(String[] args) {
        //Incapsulamento
        //Modificatori
        // public, private, protected, package o default
        Test t = new Test("public", "package", "protected", "private");
        System.out.println("Public " + t.var1);
        System.out.println("Package " + t.var2);
        System.out.println("Protected " + t.var3);
        System.out.println("Private " /*+ t.var4*/);
    }
}

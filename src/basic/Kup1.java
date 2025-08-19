package basic;
public class Kup1 {
    private Kup1() {
        System.out.println("Object created! kup1");
    }
    
    public static Kup1 createObject() {
        return new Kup1(); // Allowed to call the private constructor here
    }
}


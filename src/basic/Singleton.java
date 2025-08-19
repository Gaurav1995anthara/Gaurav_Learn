package basic;

public class Singleton {

	private static Singleton instance; // Single instance

    // Private constructor
    private Singleton() {
        System.out.println("Singleton object created!");
    }

    // Static method to get the single instance
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton(); // Create the object only once
        }
        return instance;
    }
}

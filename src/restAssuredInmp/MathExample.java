package restAssuredInmp;

public class MathExample {

	public static MathOperations getOperations() {
		MathOperationsImpl imp = new MathOperationsImpl();
		return imp;
       // return new MathOperationsImpl();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  // We get an object that implements the MathOperations interface
        MathOperations operations = getOperations();

        // Perform add and sub operations
        int additionResult = operations.add(10, 5);
        int subtractionResult = operations.sub(10, 5);

        // Print results
        System.out.println("Addition Result: " + additionResult);
        System.out.println("Subtraction Result: " + subtractionResult);
    }

    // This method returns an object of MathOperations (interface), but actually
    // returns an instance of MathOperationsImpl (the concrete implementation)
    

}

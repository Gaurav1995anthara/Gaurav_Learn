package lambda_object_passing;

public class TestRunner {

	public static void perform(Animal animal) {
		animal.run();
	}
	public static void main(String[] args) {
		
		perform(new Cat());

	}

}

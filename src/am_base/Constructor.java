package am_base;

class Parents{
	
	public Parents() {
		
		System.out.println("Parent");
	}
}

public class Constructor extends Parents{
	
	public Constructor(){
		
		System.out.println("child");
	}

	public Constructor(int a) {
		this();
		System.out.println("child" + a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Parents p = new Constructor(5);
	}

}

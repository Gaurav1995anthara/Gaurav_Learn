package basic;

public class BK {

	{
		System.err.println("non-static");
	}
	
	static {
		System.err.println("static");
	}
	
	BK(){
		System.err.println("con");
	}
	
	public void add() {
		System.err.println("non-static method");
	}
	
	public static void sub() {
		System.err.println("static method");
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("---------");
		BK b = new BK();
		System.out.println("---------");
		BK b1 = new BK();
		System.out.println("---------");
		BK b2 = new BK();
		System.out.println("---------");
	}

}

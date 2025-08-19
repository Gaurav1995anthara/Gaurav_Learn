package constructors;

public class Static_variable {

	static int a = 10;
	
	Static_variable(){
		
		System.out.println(this.a);
	}
	
	public static void add(int b) {
		
		a = b;
		System.out.println(a);
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Static_variable v = new Static_variable();
		v.add(100);
	}

}

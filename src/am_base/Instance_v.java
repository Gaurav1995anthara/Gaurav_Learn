package am_base;

public class Instance_v {

	private int a;
	private int b = 20;
	final int k = 90;
	
	private void add() {
		
	//	k = 300;  // trying to change final but compile time exception
		a = 200;
		int c = a + b;
		System.out.println(c);
	}
	
	public static void sub()
	{
	//	int d = a + b;   // connot use instance variable inside static method or static block
		
		// If we want to use create object of it and then use
		Instance_v l = new Instance_v();
		l.a = 100;
		int c = l.a + l.b;
		System.out.println(c);
		l.b = 500;
		int d = l.a + l.b;
		System.out.println(d);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Instance_v v = new Instance_v();
		v.add();
		Instance_v.sub();
	}

}

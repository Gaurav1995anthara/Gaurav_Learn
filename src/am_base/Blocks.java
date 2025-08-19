package am_base;

public class Blocks {

	int a;
	int b = 20;
	static int c;
	static int d = 40;
	static
	{
	//	a = 200;    // compile time error
	//	b = 30;     // compile time error
		c = 300;
		d = 400;
		int z = 60;   // local variable
		System.out.println(c);
		System.out.println(d);
		System.out.println(z);
	}
	
	{
		a = 20;
		b = 40;
		c = 60;
		d = 90;
		int z = 100;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(z);
		
	}
	
	Blocks(){
		
		a = 20;
		b = 40;
		c = 60;
		d = 90;
		int z = 100;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(z);
	}
	
	
	public void add() {
		
		a = 20;
		b = 40;
		c = 60;
		d = 90;
		int z = 100;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(z);
	}
	
	public static void sub() {
		
		a = 20;           // compile time error
		b = 40;           // compile time error
		c = 60;
		d = 90;
		int z = 100;
		System.out.println(c);
		System.out.println(d);
		System.out.println(z);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Blocks v = new Blocks();
		v.add();
		sub();
	}

}

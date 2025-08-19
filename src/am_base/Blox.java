package am_base;

public class Blox {

	static {
		
		System.out.println("static block");
	}
	
	{
		System.out.println("non-static");
	}
	
	public void add() {
		System.out.println("add");
	}
	
	public static void sub() {
		System.out.println("sub");
	}
	
	Blox(){
		System.out.println("constructor");
	}
	public static void main(String[] args) {
		
		Blox b = new Blox();
		b.add();
		b.sub();
		System.out.println("==============");
		Blox b1 = new Blox();
		b1.add();
		b1.sub();
		System.out.println("==============");
		Blox b2 = new Blox();
		b2.add();
		b2.sub();
	}
}

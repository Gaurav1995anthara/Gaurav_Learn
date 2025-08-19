package basic;

public class Locall {

	int c = 20;
	int g;
	static int d = 10;
	static int r;
	static
	{
		int s = 40;    // local
		r = 100;
		g = 200;
		System.out.println(c);
		System.out.println(d);
		
	}
	
	
	{
		int s = 40;    // local
		r = 100;
		g = 200;
		System.out.println(c);
		System.out.println(d);
		
	}
	
	Locall(){
		int s = 40;    // local
		r = 100;
		g = 200;
		System.out.println(c);
		System.out.println(d);
		
		
	}
	
	
	public void add() {
		
		int s = 40;    // local
		r = 100;
		g = 200;
		System.out.println(c);
		System.out.println(d);

	}
	
	public static void sub() {
		
		int s = 40;    // local
		r = 100;
		g = 200;
		System.out.println(c);
		System.out.println(d);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Locall l = new Locall();
		l.add();
		
	}

}

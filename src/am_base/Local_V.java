package am_base;

public class Local_V {

	int p;
	int q = 20;
	final int r = 30;
	
	static int g;
	static int h = 30;
	
	static
	{
		p = 222;
		Local_V m = new Local_V();
		m.p = 200;
		m.q = 90;
		
		g = 909;
		h = 9393;
		
		
	}
	
	public void add() {
		
		// connot use access modifiers with local variables
		// connot use static with local variables
		// we need to initialize the local variables. It dosen't provide default value
		// stored in stack
		
		int a = 10;
		int b = 20;
		final int k;
		int c = a + b;
		k = 20 + c;
		
		System.out.println(c);
		
		p = 40;
		q = 50;
		int z = p + q;
		
		g = 909;
		h = 9393;
	}
	
	public static void sss() {
		
		Local_V m = new Local_V();
		m.p = 200;
		m.q = 90;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Local_V v = new Local_V();
		v.add();
	}

}

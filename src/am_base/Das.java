package am_base;

public class Das {

	int a = 50;
	static int b = 20;
	
	public void add() {
		
		b = b + a;
		System.out.println(a);
		System.out.println(b);
		
		a = b;
		
		System.out.println(a);
		System.out.println(b);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Das d1 = new Das();
		d1.add();
		
		d1.a = 100;
		System.out.println(d1.a);
		Das d2 = new Das();
		System.out.println(d2.a);
		System.out.println(d2.b);
		
		
		
	}

}

package am_base;

public class Static_v {

	private static int a;
	private static int b = 20;
	public static final int p = 90;
	
	private int s;
	private int q = 500;
	
	public void add() {
		
		s = 200;
		q = 550;
		sub();
		
		a = 100;
		b = 30;
		int c = a + b;
		System.out.println(c);
		System.out.println(a);
	}
	
	public static void sub() {
		
		
		s = 490;
		q = 789;
		add();
		
		a = 50;
		System.out.println(a);
		int d = a + b;
		System.out.println(d);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Static_v u = new Static_v();
		u.add();
		Static_v.sub();
	}

}

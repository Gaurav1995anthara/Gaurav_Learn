package basic;

interface Inter{
	
	static final int h = 10;
	
	public abstract void apj();
	
	default void sub() {
		System.out.println("pa");
	}
	
	public static void mul1() {
		System.out.println("mul1");
	}
	
	private void div1() {
		System.out.println("div1");
	}
}
interface Interff {

	
	public abstract void apj();
	
	
	public abstract void add();
	
	default void sub() {
		System.out.println("chi");
	}
	
	public static void mul1() {
		System.out.println("mul");
	}
	
	private void div() {
		System.out.println("div");
	}
}


public class LOO implements Inter, Interff{

	
	@Override
	public void add() {
		
		System.out.println("add---");
	}

	@Override
	public void apj() {
		
		System.out.println("apjj---");
	}
	
	
	
	@Override
	public void sub() {
		
		//Inter.super.sub();
		//System.out.println("after override");
	}
	
	public static void mul1() {
		
		System.out.println("static override");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		LOO l = new LOO();
		l.add();
		l.apj();
		l.sub();
	//	l.sub1();
		l.mul1();
	
		
		
	}



}

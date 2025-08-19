package basic;
interface InterKO{
	
	public abstract void apj();
	
	default void sub() {
		div1();
		System.out.println("pa");
	}
	
	public static void mul1() {
		System.out.println("mul1");
	}
	
	private void div1() {
		System.out.println("div1");
	}
}
public class LIO implements InterKO {
	
	
	@Override
	public void apj() {
		System.out.println("apjjjj");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		LIO k = new LIO();
		k.apj();
		k.sub();
		InterKO.mul1();
	}

	

}

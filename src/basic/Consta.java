package basic;
class Consta1{
	
	public Consta1() {
		
		System.out.println("consta1");
	}
	
	public void add() {
		System.out.println("add");
	}
	
	public void oo() {
		System.out.println("oo");
	}
}
public class Consta extends Consta1{

	public Consta() {
		//System.out.println("consta");
		this(3,4);
	}
	
	public Consta(int a, int b) {
		System.out.println(a);
	}
	
	
	public void sub() {
		System.out.println("sub");
	}
	
	public void mul() {
		System.out.println("mul");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Consta c = new Consta();
	}

}

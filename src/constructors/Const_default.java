package constructors;

class parent_default{
	
	public void add() {
		System.out.println(" p -add");
	}
	
	public void sub() {
		System.out.println("p - sub");
	}
}
public class Const_default extends parent_default {
	
	public Const_default(int a, int b) {
		
		System.out.println("c - const" + a + b);
	}
	
	public void add() {
		System.out.println(" c -add");
	}
	
	public void sub() {
		System.out.println("c - sub");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Const_default c = new Const_default(5,6);
		c.add();
		c.sub();
	}

}

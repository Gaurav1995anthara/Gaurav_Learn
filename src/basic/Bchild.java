package basic;
class Aparent{
	
	public void add() {
		System.out.println("add");
	}
	
	public static void sub() {
		System.out.println("p - sub");
	}
}
public class Bchild extends Aparent{

	public static void sub() {
		System.out.println("sub");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Aparent a = new Bchild();
		a.sub();
	}

}

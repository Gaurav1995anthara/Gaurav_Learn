package strings_learn;
final class Jaku {

	private static final String gv = "gaurav";

	public static String getgv() {
		return gv;
	}

	public static void add() {
		System.out.println("jku-add");
	}

	public void sub() {
		System.out.println("hsgdhsvh");
	}

	public void mul() {
		add();
	}

}
public class PLA  {

	public static void div() {

		//Jaku.gv = "amu";

		System.out.println(Jaku.getgv());
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PLA v = new PLA();

		v.div();
	}

}

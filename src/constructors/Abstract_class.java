package constructors;
abstract class Parent_abs{
	
	Parent_abs(int a,  int b) {
	}
	Parent_abs() {
	}
	abstract void add();
}
public class Abstract_class extends Parent_abs{

	Abstract_class(){
		super(8,9);
		System.out.println("child const");
	}

	@Override
	void add() {
		System.out.println("child - add");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Abstract_class a = new Abstract_class();
		a.add();
	}

}

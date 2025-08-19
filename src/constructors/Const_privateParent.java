package constructors;

//By default parent will have default constructor, if you don't provide constructor any in parent.
// so in child class it will go to child constructor and by defualt will call super() and go to parent class constructor. In parent class constructor it will see as default and come back to child constructor

class ParentConst{
	
	private ParentConst() {
		
		System.out.println("p - const");
	}
	public void add() {
		System.out.println("p-add");
	}
	
	public void sub() {
		System.out.println("p - sub");
	}
}
public class Const_privateParent extends ParentConst{
	
	public Const_privateParent(){
		
		System.out.println("c - const");
	}

	public void add() {
		System.out.println("c - child");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ParentConst a = new Const_privateParent();
		a.add();
		a.sub();
		
	}

}

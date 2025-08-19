package constructors;
class Parent_p{
	
	Parent_p(){
		System.out.println("parent - default - const");
	}
	
	Parent_p(int a, int b){
		System.out.println("parent - para - const");
	}
	public void add() {
		System.out.println("parent - add");
	}
}
public class Child_con extends Parent_p{

	public void add() {
		System.out.println("child - add");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent_p v = new Child_con();
		v.add();
	}

}

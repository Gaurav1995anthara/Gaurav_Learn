package constructors;
class Parent_para{
	
	Parent_para() {
			System.out.println("para - def - cont");
		}
	 
	 Parent_para(int a, int b) {
		
		System.out.println("para - parent - cont");
	}
	 
		public void add() {
		System.out.println("p - add");
	}		
}
public class Para extends Parent_para{

	Para(){	
		super(9,9);
		System.out.println(" 0 arg - child - cont");
	}
	
	public void add() {
		System.out.println("c - add");
	}
	
	public void sub() {
		System.out.println("c - sub");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Para p = new Para();
		p.add();
		p.sub();		
	}
}

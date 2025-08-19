package childParent;

public class Bchild extends Ahead{

	public void mul() {
		System.out.println("mul");
	}
	
	
	public void div() {
		System.out.println("div");
	}
	
	public static void pag() {
		System.out.println("paaaaaaal");
	}
	
	public void add() {
		System.out.println("ovr - add");
	}
	
	public static void dd() {
		System.out.println("ovr - dd");
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Ahead a = new Ahead();
		a.add();
		a.sub();
		a.dd();
		
		System.out.println("1111111111111111111");
		
		Ahead b = new Bchild();
		b.add();
		b.sub();
		b.dd();
		
		
		
		System.out.println("2222222222222222222222");
		
		Bchild c = new Bchild();
		c.add();
		c.sub();
		c.dd();
		c.mul();
		c.div();
		c.pag();
		
		
	}

}

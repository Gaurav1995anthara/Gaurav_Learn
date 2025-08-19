package basic;

public class Retu {

	public Retu add() {
		System.out.println("add");
		sub(this);
		return this;
	}
	
	
	public Retu sub(Retu x) {
		System.out.println("sub");
		x.mul();
		return this;
	}
	
	
	public Retu mul() {
		System.out.println("mul");
		return this;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Retu r = new Retu();
		
		r.add();
		
		// Retu r1 = r.add();
	}

}

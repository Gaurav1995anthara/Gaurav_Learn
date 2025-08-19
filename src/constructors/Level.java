package constructors;
class Pkas{
	
	Pkas(){
		System.out.println("pppp");
	}
	
	public void div() {
		System.out.println("divv");
	}
}
public class Level extends Pkas{

	Level(){
		
		this.add();
		this.sub();
		super.div();
	}
	
	public void add() {
		System.out.println("add");
	}
	
	public void sub() {
		System.out.println("sub");
	}
	
	public void mul() {
		System.out.println("mul");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Level b = new Level();
		
	}

}

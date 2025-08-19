package basic;
abstract class ABS{
	
	ABS(){
		
		System.out.println("parent");
	}

	
	ABS(int a, int b){
		this();
		System.out.println(a);
		System.out.println(b);
	}
	
	public void mul() {
		System.out.println("mul");
	}
	
	public void subbb() {
		System.out.println("subbbb");
	}
	
}
public class ABSFIN extends ABS{
	 static int a = 200;
	public  ABSFIN(int a, int b){
		
		this();
		System.out.println(a);
		System.out.println(b);
	}
	
	ABSFIN(){
		super(4,5);
		this.add();
		this.sub();
		super.mul();
		System.out.println("child");
	}
	
	
	public  void add() {
		System.out.println("c-add");
		System.out.println(this.a);
	}
	
	public static void sub() {
		System.out.println("c-sub");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

			
		ABSFIN b = new ABSFIN(10,20);
		b.add();
		b.subbb();
		
	}

}

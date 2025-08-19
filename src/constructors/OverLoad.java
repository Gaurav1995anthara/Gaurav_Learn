package constructors;
 abstract class PKS{
	
	 int a = 10;
	
	 public abstract static void add() {
		 System.out.println("aaaa");
	 }
	 
	 
}
public class OverLoad extends PKS{

	 int a = 20;
	
	 void add() {
		
		System.out.println("b");
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PKS i = new OverLoad();
		i.add();
		System.out.println(i.a);
		
		
	}

}

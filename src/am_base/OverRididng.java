package am_base;

 class Child {

	public void add() {
			System.out.println("add-parent");
		}
		
	public int sub() {
			int a = 50;
			int b = 30;
			int c = a - b;
			return c;
	 }
		
}
	
 public class OverRididng extends Child{
		
		public void add() {
			System.out.println("add-chi");
		}
		
		public int sub() {
			int a = 100;
			int b = 50;
			int c = a - b;
			return c;
			
		}
		
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			Child v = new OverRididng();
			v.add();
			System.out.println(v.sub());
			
		}

	}
	


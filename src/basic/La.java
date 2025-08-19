package basic;

public class La {

	 int a=5;
	 int b;
	 int c;
	
	public  void add() {
		
		 //a = 20;
		 b = 30;
		 
		System.out.println(a);
		c = a + b;
		System.out.println(c);
		a = c;
		System.out.println(a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		La l = new La();
		l.add();
		La l1 = new La();
		l1.add();
	}

}

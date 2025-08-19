package basic;

public class Saticcc {

	static int a = 10;
	static int b;
	int c = 30;
	int d;
	
	static {
		
		b = 100;
	//	d = 200;
		System.out.println("hello");
		System.out.println(a);
		System.out.println(b);
	//	System.out.println(c);
			
	}
	{
		  
		    b = 1000;
			d = 200;
			System.out.println("hello non static block");
			System.out.println(a);
			System.out.println(b);
			System.out.println(c);
			System.out.println(d);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("mainss");
		Saticcc c = new Saticcc();
		
	}

}

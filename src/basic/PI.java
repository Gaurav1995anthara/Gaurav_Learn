package basic;

public abstract class PI {

	int a;
	int b = 20;
	PI(){
		
		a = 10;
		b = 30;
		System.out.println(a);
		System.out.println(b);
		add();
		sub();
	}
	
	
	{
		a = 20;
		b= 40;
		System.out.println(a);
		System.out.println(b);
	}
	
	public abstract void add();
	
	public abstract static void sub();
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PI  v = new PI();
		System.out.println("outside--------" + v.b);
		v.add();
		PI.sub();
		sub();
		
	}

}

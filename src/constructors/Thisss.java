package constructors;

public class Thisss {
	 int a = 5;
	 int b = 10;
	
	public int add(int a, int b) {
		System.out.println(a + "-----1------> " + b);
		this.a = a;
		this.b = b;
		System.out.println(a + "-----2------> " + b);
		System.out.println(this.a + "-----3------> " + this.b);
		
		return this.a;
	}
	
	public void sub(int a, int b) {
		
		int ans = add(this.a,this.b);
		System.out.println("sub");
		int ans1 = add(a,b);
		
		System.out.println(ans);
		System.out.println(ans1);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Thisss v = new Thisss();
		v.sub(100,200);
	}

}

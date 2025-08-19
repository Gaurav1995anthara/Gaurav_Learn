package basic;

import java.util.Arrays;

public class PTest {

	static int a;
	
	int d;
	
	
	final static int g;
	final int op;
	
	static {
		
		a = 10;
		static int s;
		static int z = 200;
		System.out.println(a);
		
		d = 500;
		int e = 99;
		int f;
		
	}
	
	{
		
		a = 20;
		static int s;
		static int z = 200;
		System.out.println(a);
		
		d = 500;
		int e = 99;
		int f;
		op=2222;
	}
	
	PTest(){
		a = 30;
		static int s;
		static int z = 200;
		System.out.println(a);
		
		d = 500;
		int e = 99;
		int f;
	}
	public static void add() {
		
		a = 40;
		static int s;
		static int z = 200;
		System.out.println(a);
		
		d = 500;
		int e = 99;
		int f;
	}
	
	public void sub() {
		
		a = 50;
		static int s;
		static int z = 200;
		System.out.println(a);
		
		d = 500;
		int e = 99;
		int f;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PTest p = new PTest();
		p.add();
		p.sub();
	}

}

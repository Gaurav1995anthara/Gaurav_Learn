package am_base;

class Test2 extends Test1{
	
	void sub() {
		System.out.println("test2 - sub");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Test1.kk();
		
		Test2 t = new Test2();
		t.add();
		t.sub();
		
		Test1 tt = new Test1();
		tt.add();
	}

}

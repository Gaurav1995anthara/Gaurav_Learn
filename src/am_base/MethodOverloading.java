package am_base;

public class MethodOverloading {

	public void add(int a, int b) {
		
	}
	
	public void add(int a, float b) {
		
	}
	
	public static abstract void add(float a, int c) {
		
	}
	
	public static void add(int a, int b, int c) {
		
	}
	
	public static final void add(int a, int b, float d) {
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodOverloading v = new MethodOverloading();
		v.add(10, 20);
		v.add(10, 30.0f);
	}

}

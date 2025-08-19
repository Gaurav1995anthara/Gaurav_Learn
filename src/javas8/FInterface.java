package javas8;

interface Learn {
	
	public void m1();
}

public class FInterface {

	public static void main(String[] args) {
	

		Learn learn = () -> {
			System.out.println("perform add");
			};
			
			learn.m1();	
			
	}

	
	
}

package exceptionHandling;

import java.io.IOException;

public class Exc {

	public void add(){
		
		try {
		sub();
		}catch(Exception e) {
			System.out.println("hey handle here");
		}
	}
	
	public void sub() throws InterruptedException {
		
		did();
	}
	
	public void did() throws InterruptedException {
		
		
		Thread.sleep(1000);
	}
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		Exc v = new Exc();
		
		 v.add();
		
		
		
		
		
		
	}

}

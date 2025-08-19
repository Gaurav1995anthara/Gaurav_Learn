package collections_java;

import java.util.ArrayList;

public class IndexOf_collectionMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ArrayList<Integer> arr = new ArrayList<Integer>(5); 
		  
		  // using add() to initialize values 
		  arr.add(10); 
		  arr.add(20); 
		  arr.add(30); 
		  arr.add(40); 
		  arr.add(20); 
		  
		  System.out.println(arr.indexOf(20));
	}

}

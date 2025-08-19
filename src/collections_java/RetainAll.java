package collections_java;

import java.util.ArrayList;

public class RetainAll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ArrayList<Integer> arr = new ArrayList<Integer>(5); 
		  
		  // using add() to initialize values 
		  arr.add(10); 
		  arr.add(20); 
		  arr.add(30); 
		  arr.add(40); 
		 
		  
		  ArrayList<Integer> arr1 = new ArrayList<Integer>(5); 
		  
		  // using add() to initialize values 
		  arr1.add(101); 
		  arr1.add(202); 
		  arr1.add(303); 
		  arr1.add(40); 
		  arr1.add(20); 
		  
		  ArrayList<Integer> arr2 = new ArrayList<Integer>(5); 
		  
		  // using add() to initialize values 
		  arr2.add(1011); 
		  arr2.add(2022); 
		  arr2.add(303); 
		  arr2.add(40); 
		  arr2.add(20); 
		  
		 arr.retainAll(arr1);
		 arr1.retainAll(arr2);
		 
		 System.out.println(arr);
		 System.out.println(arr1);
		 
	}

}

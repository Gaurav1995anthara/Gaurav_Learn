package collections_java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Retain_all_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = new int[] {1,2,3,4,5,6};
		int b[] = new int[] {1,2,4};
		int c[] = new int[] {1,7,6};
		
		 // Correct usage: Convert the int array to a List<Integer>
        ArrayList<Integer> l = new ArrayList<>(Arrays.asList(
            Arrays.stream(a)    // Stream the int array
                  .boxed()       // Convert each int to Integer
                  .toArray(Integer[]::new) // Collect the stream into an Integer array
        ));
   
        ArrayList<Integer> m = new ArrayList<>(Arrays.asList(
        		Arrays.stream(b)
        		.boxed()
        		.toArray(Integer[]::new)
        		));
        
        ArrayList<Integer> n = new ArrayList<>(Arrays.asList(
        		Arrays.stream(c)
        		.boxed()
        		.toArray(Integer[]::new)
        		));
        
       
        l.retainAll(m);
        l.retainAll(n);
   
        System.out.println("List: " + l);
		
		
	}

}

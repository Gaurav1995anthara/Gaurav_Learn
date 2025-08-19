package programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class Third_largest_element_in_array_16th_monday {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer a[] = {45, 51, 28, 75, 49, 42};
		
		TreeSet<Integer> tr = new TreeSet<Integer>();
		
		for(Integer i : a) {
			if(!tr.contains(i)) {
				tr.add(i);
			}
		}
		
		ArrayList<Integer> ar = new ArrayList<Integer>(tr);
		
		Collections.reverse(ar);
		
		System.out.println(ar);
		
		System.out.println(ar.get(3));
		
		
		
	}

}

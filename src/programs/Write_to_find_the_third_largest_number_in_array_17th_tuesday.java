package programs;

import java.util.TreeSet;

public class Write_to_find_the_third_largest_number_in_array_17th_tuesday {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {2,4,1,5,3,6};
		
		TreeSet<Integer> tr = new TreeSet<Integer>();
		
		for(Integer i : a) {
			
			if(!tr.contains(i)) {
				tr.add(i);
			}
		}
		
		int third = 0;
		int count = 1;
		
		for( Integer k : tr.descendingSet()) {
			if(count == 3) {
				third = k;
				break;
			}else {
				count++;
			}
		}
		
		
		
		System.out.println(third);
	}

}

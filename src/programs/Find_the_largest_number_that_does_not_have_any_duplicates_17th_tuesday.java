package programs;

import java.util.HashMap;
import java.util.Map;

public class Find_the_largest_number_that_does_not_have_any_duplicates_17th_tuesday {

	public static void largest(int[] ar) {
	
		/*
	HashSet<Integer> hs = new HashSet<Integer>();
	
		for(Integer i  : ar) {
			
			if(!hs.contains(i)) {
				hs.add(i);
			}
		}
		
		TreeSet<Integer> tr = new TreeSet<Integer>(Collections.reverseOrder());
		tr.addAll(hs);
		
		System.out.println(tr.first());
		*/
		
		HashMap<Integer,Integer> hs = new HashMap<Integer,Integer>();
		
		for(Integer i  : ar) {
			if(!hs.containsKey(i)) {
			hs.put(i, hs.getOrDefault(i, 0)+1);
		}else {
			hs.put(i, hs.get(i)+1);
		}
		}
		
		int largest = Integer.MIN_VALUE;
		
		for(Map.Entry<Integer, Integer> vl : hs.entrySet()) {
			
			if(vl.getValue() == 1 && vl.getKey() > largest) {
				 largest = vl.getKey();
			}
		}
		
		System.out.println(largest);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] ar = {4,3,2,7,3,4,8,8};
		largest(ar);
		
	}

}

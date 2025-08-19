package collections_java;

import java.util.HashSet;

public class Hashset {

	public boolean add(E e) {
		
		 return map.put(e, PRESENT) == null;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashSet<Integer> h = new HashSet<Integer>();
		
		h.add(10);
		h.add(20);
		h.add(30);
		h.add(40);
		h.add(10);
		
		System.out.println(h);
		}

	
	
}

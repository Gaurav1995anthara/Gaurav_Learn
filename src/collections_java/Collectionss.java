package collections_java;

import java.util.ArrayList;

public class Collectionss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> ar = new ArrayList<Integer>();
		ar.add(10);
		ar.add(2);
		ar.add(20);
	
		System.out.println(ar.get(0));
		System.out.println(ar.get(1));
		System.out.println(ar.get(2));
		
	
		
		ar.set(2, 100);
		ar.set(1, 200);
		
		System.out.println(ar);
	}

}

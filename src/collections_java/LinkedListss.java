package collections_java;

import java.util.LinkedList;
import java.util.Stack;

public class LinkedListss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedList<Integer> ar = new LinkedList<Integer>();
		ar.add(10);
		ar.add(2);
		ar.add(20);
		
		Stack<Integer> s = new Stack<Integer>();
		
	
		System.out.println(ar.get(0));
		System.out.println(ar.get(1));
		System.out.println(ar.get(2));
		
		ar.set(2, 100);
		ar.set(1, 200);
		
		System.out.println(ar);
	}

}

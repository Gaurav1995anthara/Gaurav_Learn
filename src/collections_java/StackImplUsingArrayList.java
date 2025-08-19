package collections_java;

import java.util.ArrayList;

import collections_java.StackImpl.Node;

public class StackImplUsingArrayList {

	static ArrayList<Integer> arr = new ArrayList<Integer>();
	public static boolean isEmpty() {
		
		if(arr.size() == 0) {
			return true;
		}
		return false;
	}
	
	public static void push(int data) {
		
		arr.add(data);
		
	}
	
	public static int pop() {
		
		if(isEmpty()) {
			return -1;
		}
		int pop = arr.get(arr.size()-1);
		arr.remove(arr.size()-1);
		return pop;
	}
	
	public static int peek() {
		
		if(isEmpty()) {
			return -1;
		}
		int peek = arr.get(arr.size()-1);
		return peek;
	}
	
	public static void display() {
		
		if(isEmpty()) {
			System.out.println("Nothing to display");
		}
		
		while(!isEmpty()) {
			System.out.println(peek());
			pop();
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StackImplUsingArrayList s = new StackImplUsingArrayList();
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.push(50);
		
		s.display();
	}

}

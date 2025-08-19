package collections_java;

import java.util.Stack;

public class StackImpl {

	public static Node head;
	
	static class Node {
		
		int data;
		Node next;
		
		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	
		public static boolean isEmpty() {
			if(head == null) {
				return true;
			}
			return false;
		}
		
		public static void push(int data) {
			
			Node node = new Node(data);
			if(isEmpty()) {
				head = node;
				return;
			}
			
			node.next = head;
			head = node;
		}
		
		public static int pop() {
			
			if(isEmpty()) {
				return -1;
			}
			
			int top = head.data;
			head = head.next;
			return top;
			
		}
		
		public static int peek() {
			
			if(isEmpty()) {
				return -1;
			}
			
			int peek = head.data;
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

		StackImpl s = new StackImpl();
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.push(50);
		
		s.display();
	}

}

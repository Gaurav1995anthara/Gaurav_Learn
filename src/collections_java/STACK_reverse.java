package collections_java;

import java.util.Stack;

public class STACK_reverse {

public static void pushToBottom(int data, Stack<Integer> s) {
		
		if(s.isEmpty()) {
			s.push(data);
			return;
		}
		int top = s.pop();
		pushToBottom(data,s);
		s.push(top);
		
	}

	
	public static void reverse(Stack<Integer> s) {
		
		if(s.isEmpty()) {
			return;
		}
		int top = s.pop();
		reverse(s);
		pushToBottom(top,s);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stack<Integer> s = new Stack<Integer>();
		s.add(10);
		s.add(20);
		s.add(30);
		
		reverse(s);
		
		while(!s.isEmpty()) {
			System.out.println(s.peek());
			s.pop();
		}
	}

}

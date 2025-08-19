package programs;

import java.util.Stack;

public class Parenthesis_Checker {

	public static boolean ParCheck(String a) {
		
		Stack<Character> s = new Stack<Character>();
		
		for(int i=0;i<a.length();i++) {
			
			char c =  a.charAt(i);
			
			if(c == '{' || c == '(' || c == '[') {
				s.push(c);
			}else if(s.isEmpty()) {
				return false;
			}else if(!isMatching(s.peek(),c)) {
				return false;
			}else {
				s.pop();
			}
		}
		return s.isEmpty();
	}
	
	public static boolean isMatching(char a, char b) {
		
		if(a == '(' && b == ')' || a == '{' && b == '}' || a == '[' && b == ']') {
			return true;
		}else {
			return false;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "[(({}))]";
		System.out.println(ParCheck(a));
	}

}

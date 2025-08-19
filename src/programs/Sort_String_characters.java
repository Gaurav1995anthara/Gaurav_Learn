package programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sort_String_characters {

	public static void sort(String a) {
		
		ArrayList<Character> s = new ArrayList<Character>();
		
		for(Character i : a.toCharArray()) {
			
			s.add(i);
		}
		
		Collections.sort(s);
		System.out.println(s.toString());
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav";
		sort(a);
	}

}

package programs;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class Remove_duplicate_characters_in_a_Stringss {

	public static String remove(String s) {
	/*	
		LinkedHashSet<Character> hs = new LinkedHashSet<Character>();		
		char c[] = s.toCharArray();		
		for(Character i : c) {			
			if(!hs.contains(i)) {
				hs.add(i);
			}
		}
		
		return hs;
	*/
			
		StringBuffer result = new StringBuffer();
		
		for(int i=0;i<s.length();i++) {
			
			if(!result.toString().contains(String.valueOf(s.charAt(i)))) {
				
				result = result.append(s.charAt(i));
			}
		}
		
		return result.toString();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "googledatas";
		
		String ans = remove(s);
		System.out.println(ans);
		
	}

}

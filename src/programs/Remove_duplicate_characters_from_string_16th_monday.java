package programs;

import java.util.LinkedHashSet;
import java.util.stream.Collectors;

public class Remove_duplicate_characters_from_string_16th_monday {

	public static String removeDup(String input) {
		
		char c[] = input.toCharArray();
		LinkedHashSet<Character> lhs = new LinkedHashSet<Character>();
		
		for(Character i : c) {
			
			if(!lhs.contains(i)) {
				lhs.add(i);
			}
		}
		
		return lhs.stream()
        .map(String::valueOf)  // Convert each Character to String
        .collect(Collectors.joining());  // Join them without delimiter
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "programming";
		String ans =  removeDup(input);
		System.out.println(ans);
		
	}

}

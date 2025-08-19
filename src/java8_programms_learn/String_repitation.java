package java8_programms_learn;

import java.util.stream.IntStream;

public class String_repitation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String input = "a2b2c1d3";

	        // Process the input string using Streams
	        String output = IntStream.range(0, input.length()) // Stream over indices
	                .filter(i -> Character.isLetter(input.charAt(i))) // Find positions of letters
	                .mapToObj(i -> String.valueOf(input.charAt(i)).repeat(Character.getNumericValue(input.charAt(i + 1)))) // Repeat letters
	                .reduce("", (s1, s2) -> s1 + s2); // Concatenate the results

	        System.out.println(output); // Output: aabbcddd
	}

}

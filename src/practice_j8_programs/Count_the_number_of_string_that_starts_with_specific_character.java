package practice_j8_programs;

import java.util.Arrays;
import java.util.List;

public class Count_the_number_of_string_that_starts_with_specific_character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> fruits = Arrays.asList("banana","cherry","bamboo","chikku","apple","orange");
		long ans = fruits.stream().filter( i -> i.startsWith("ba")).count();
		System.out.println(ans);
		
		//---------------------------------------------------------
		
		fruits.stream().filter(i -> i.startsWith("ba")).forEach(i -> System.out.println(i));
		
	}

}

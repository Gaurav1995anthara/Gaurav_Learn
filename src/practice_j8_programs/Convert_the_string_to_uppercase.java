package practice_j8_programs;

import java.util.Arrays;
import java.util.List;

public class Convert_the_string_to_uppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> fruits = Arrays.asList("banana","cherry","bamboo","chikku","apple","orange");
		
		fruits.stream().map(i -> i.toUpperCase()).forEach(i -> System.out.println(i));
	}

}

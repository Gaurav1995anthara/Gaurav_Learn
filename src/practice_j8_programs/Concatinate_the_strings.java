package practice_j8_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Concatinate_the_strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> fruits = Arrays.asList("banana","cherry","bamboo","chikku","apple","orange");
		
		String ans = fruits.stream().collect(Collectors.joining(", "));
		System.out.println(ans);
		
		//-------------------------------------------
		
		String anss = fruits.stream()
        .reduce((str1, str2) -> str1  + ", " + str2).get();
		
		System.out.println(anss);
	}

}

package practice_j8_programs;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Find_the_duplicates_numbers_in_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {1,3,5,7,2,1,3,4,5,1,3,9};
		
		Arrays.stream(a).boxed().collect(Collectors.groupingBy(i -> i, Collectors.counting()))
		.entrySet().stream().filter(i -> i.getValue() > 1)
		.forEach(i -> System.out.println(i.getKey() + "--" + i.getValue()));
		
		//------------------------------------------
		
		Arrays.stream(a).boxed().collect(Collectors.groupingBy(i -> i, Collectors.counting()))
		.entrySet().stream().filter(i -> i.getValue() > 1).map(Map.Entry :: getKey)
		.forEach(i -> System.out.println(i));
		
		
		
		
	}

}

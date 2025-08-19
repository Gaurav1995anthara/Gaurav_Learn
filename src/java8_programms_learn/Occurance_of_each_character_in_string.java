package java8_programms_learn;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Occurance_of_each_character_in_string {

	public static void main(String[] args) {
		
		String s = "gauravisrunning";
		String[] arr = s.split("");
		
		 Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
				.forEach((l,m)-> System.out.println(l + "-->" + m));
		
		
		System.out.println("----------------------");

		s.chars().mapToObj(p -> (char) p).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		.forEach((i,j) -> System.out.println(i +"--" + j));
		
		
	}

}

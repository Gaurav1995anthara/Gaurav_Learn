package java8_programms_learn;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_the_first_repeated_character_in_a_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "gauravisrunning";
		
		
		
		String ans = Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
		.entrySet().stream()
		.filter(i -> i.getValue() >1)
		.map(i -> i.getKey())
		.findFirst()
		.orElse("no first repeated char");
		
		System.out.println(ans);
		
		System.out.println("--------------------------------");
		
		 Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream()
				.filter(i -> i.getValue() >1)
				.findFirst()
				.ifPresent(entry -> System.out.println(entry.getKey() + "--" + entry.getValue()));
		
	}

}

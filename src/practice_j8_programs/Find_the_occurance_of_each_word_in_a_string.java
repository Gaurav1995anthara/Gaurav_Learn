package practice_j8_programs;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_the_occurance_of_each_word_in_a_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "java is a programming language, java is java and is versatile";
		
		 Arrays.stream(a.split("\\s+"))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.forEach((i,j)-> System.out.println(i + "--" + j));
		
		//============================================================
		 
		 Arrays.stream(a.split("\\s+"))
			.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
			.entrySet()
			.forEach((i) -> System.out.println(i.getKey() + "--" + i.getValue()));
		 
		 
	}

}

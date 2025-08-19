package java8_programms_learn;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_unique_or_nonRepeated_character_in_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "gauravisrunning";
		
		Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream().filter(i -> i.getValue()==1)
		.map(i->i.getKey())
		.collect(Collectors.toList())
		.forEach(j -> System.out.println(j));

	}

}

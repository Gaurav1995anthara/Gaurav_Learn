package java8_programms_learn;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_First_NonRepeated_Character_in_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "gauravisrunning";
		
		String ans = Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(), () -> new LinkedHashMap<>(), Collectors.counting()))
		.entrySet().stream().filter(i -> i.getValue() == 1)
		.map(j -> j.getKey())
		.findFirst().get();
		
		System.out.println(ans);
		
		
	}

}

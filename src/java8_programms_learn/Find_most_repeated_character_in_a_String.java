package java8_programms_learn;

import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_most_repeated_character_in_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "gauravisrunning";
		
		Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.max(Map.Entry.comparingByValue())
		.map(entry -> Map.of(entry.getKey(), entry.getValue()))  // Convert to a Map with one entry
       .stream()
       .flatMap(m -> m.entrySet().stream())
       .forEach(i -> System.out.println(i.getKey() + "-->" + i.getValue()));
		
		System.out.println("---------------------");
		
		Entry<String, Long>  ans = Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.max(Map.Entry.comparingByValue()).get();
		
		if(ans!=null) {
			System.out.println(ans.getKey() + "-----" + ans.getValue());
		}
		
		
		System.out.println("---------------------");
		
		Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
				.entrySet().stream()
				.max(Map.Entry.comparingByValue())
				.ifPresent(entry -> System.out.println( entry.getKey() + "---" + entry.getValue()));
		
		
		System.out.println("---------------------");
		
		Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.max(Map.Entry.comparingByValue())
		 .map(entry -> Map.of(entry.getKey(), entry.getValue())) // Map to a map containing just the max entry
		 .get()
         .forEach((i,j) -> System.out.println(i + "--" + j));
			
	}

}

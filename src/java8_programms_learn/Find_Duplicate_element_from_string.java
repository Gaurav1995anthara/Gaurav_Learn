package java8_programms_learn;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_Duplicate_element_from_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "gauravisrunning";
		String[] arr = s.split("");
		
		 Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
				.entrySet().stream().filter((j) -> j.getValue()>1)
				.map(i -> i.getKey())
				.collect(Collectors.toList())
				.forEach(i -> System.out.println(i));
		 
		 System.out.println("--------------------");
		 
		 
		 Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
			.entrySet().stream().filter((j) -> j.getValue()>1)
			.collect(Collectors.toMap(entry -> entry.getKey(), entry -> entry.getValue()))
			.forEach((i,j) -> System.out.println(i +"--"+ j));
		 
		 
			
					
		
		
	}

}

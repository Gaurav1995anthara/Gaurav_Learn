package practice_j8_programs;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Given_a_list_of_names_groupthem_by_their_startingLetter_and_count_the_number_of_names {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] a = {"anil","bob","chintu","abhi","suresh","aniketh","bharath"};
		
		Arrays.stream(a).collect(Collectors.groupingBy(s -> s.charAt(0), Collectors.counting()))
		.forEach((i,j)-> System.out.println(i + "--" + j));
		
		//============================================
		// In the above, s.charAt() was not getting identified. so we used .map((String name) -> name)
		//  This is used when the stream already contains String objects, and you simply want to process them. The lambda in this case doesn’t actually transform anything—it’s just an explicit way of saying “pass the element as is.”
		
		Arrays.stream(a).map((String name) -> name)
		.collect(Collectors.groupingBy(s -> s.charAt(0), Collectors.counting()))
		.forEach((i,j)-> System.out.println(i + "--" + j));
		
		
	
		
	}

}

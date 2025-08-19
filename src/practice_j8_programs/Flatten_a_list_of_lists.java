package practice_j8_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Flatten_a_list_of_lists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 List<List<Integer>> listOfLists = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5, 6));
		 
		 List<Integer> flattenedList =  listOfLists.stream().flatMap(List::stream).collect(Collectors.toList());
	
		 System.out.println(flattenedList);
	}

}

package practice_j8_programs;

import java.util.Arrays;
import java.util.List;

public class Given_list_of_integers_find_starting_with_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(23,44,55,67,12,81,61,11);
		
		list.stream().filter(i -> String.valueOf(i).startsWith("1")).forEach(i -> System.out.println(i));
		
		
		//==================================================
		
		list.stream().map(i -> String.valueOf(i)).filter(i -> i.startsWith("1")).forEach(i -> System.out.println(i));
	}

}

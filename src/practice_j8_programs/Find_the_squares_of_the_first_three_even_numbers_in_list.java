package practice_j8_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Find_the_squares_of_the_first_three_even_numbers_in_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		 
		 List<Integer> ans = numbers.stream().filter(i -> i %2 == 0)
		 .map(i -> i * i)
		 .limit(3)
		 .collect(Collectors.toList());
		 
		 System.out.println(ans);
	}

}

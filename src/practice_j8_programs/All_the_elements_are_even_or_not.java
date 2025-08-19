package practice_j8_programs;

import java.util.Arrays;
import java.util.List;

public class All_the_elements_are_even_or_not {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = 	Arrays.asList(1,2,3,4,5);
		boolean ans = list.stream().allMatch(i -> i % 2 == 0);
		System.out.println(ans);
	}

}

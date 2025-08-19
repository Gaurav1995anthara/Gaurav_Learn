package practice_j8_programs;

import java.util.Arrays;
import java.util.List;

public class Count_the_even_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = 	Arrays.asList(1,2,3,4,5);
		long ans = list.stream().filter(i -> i %2 ==0).count();
		System.out.println(ans);
	}

}

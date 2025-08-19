package practice_j8_programs;

import java.util.Arrays;
import java.util.List;

public class Find_the_avarage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = 	Arrays.asList(1,2,3,4,5);
		double ans = list.stream().mapToInt(Integer::intValue).average().getAsDouble();
		System.out.println(ans);
	}

}

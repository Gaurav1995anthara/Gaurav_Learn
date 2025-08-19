package practice_j8_programs;

import java.util.Arrays;
import java.util.List;

public class Find_the_sum_of_all_the_elements_in_a_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = 	Arrays.asList(1,2,3,4,5);
		int ans = list.stream().mapToInt(i -> i).sum();
		System.out.println(ans);
		
		//--------------------------------------------------------
		
		int anss = list.stream().mapToInt(Integer::intValue).sum();
		System.out.println(anss);
		
		
		
	}

}

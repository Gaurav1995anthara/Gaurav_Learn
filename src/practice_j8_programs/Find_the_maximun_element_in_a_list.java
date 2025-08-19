package practice_j8_programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Find_the_maximun_element_in_a_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = 	Arrays.asList(31,12,33,54,35);
		int ans = list.stream().max(Comparator.naturalOrder()).get();
		System.out.println(ans);
		
		//-------------------------
		
		int ans1 = list.stream().max(Integer::compareTo).get();
		System.out.println(ans1);
		
		//------------------------------
		
		int mr = list.stream().max((a,b)->a.compareTo(b)).get();
		System.out.println(mr);
	}

}

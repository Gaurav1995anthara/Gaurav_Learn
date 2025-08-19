package practice_j8_programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class List_of_String_sort_them_based_on_increasing_order_of_length {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> b1 =Arrays.asList("or","dogpasjwh","catsza","aple","catsza");
		
		List<String> ans =b1.stream().sorted(Comparator.comparingInt(i -> ((String) i).length()).reversed()).collect(Collectors.toList());
		System.out.println(ans);
	}

}

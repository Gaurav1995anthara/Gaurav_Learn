package practice_j8_programs;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Remove_duplicate_numbers_from_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {1,3,5,7,2,1,3,4,5,1,3,9};
		
		int[] ans = Arrays.stream(a).distinct().toArray();
		System.out.println(Arrays.toString(ans));
		
		
		//===================================
		
		String b = "gauravvarma";
		
		String ans1 = b.chars().distinct().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());
		System.out.println(ans1);
		
		//-------------------------------------
		
		String[] c = {"a","b","c","a","a","d","b","s"};
		
		Object[] an = Arrays.stream(c).distinct().toArray();
		
		System.out.println(Arrays.toString(an));
		
	}

}

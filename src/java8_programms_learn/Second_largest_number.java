package java8_programms_learn;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.IntStream;

public class Second_largest_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {23, 44, 12, 67, 34, 43, 67, 45, 91};
		
		// find the second largest number

		int ans = Arrays.stream(a).distinct().boxed().sorted(Collections.reverseOrder()).skip(1).findFirst().get();
		
		System.out.println(ans);
		
		
		
		// find the second lowest number 
		
		int lowest = Arrays.stream(a).distinct().boxed().sorted().skip(1).findFirst().get();
		
		System.out.println(lowest);
		
		
		
	}

}

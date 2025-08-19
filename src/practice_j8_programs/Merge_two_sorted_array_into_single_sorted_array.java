package practice_j8_programs;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Merge_two_sorted_array_into_single_sorted_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1,3,5};
		int b[] = {2,4,6,7};
		
		int[] sort = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
		System.out.println(Arrays.toString(sort));
		
		//=========================
		
		Object[] sort1 = Stream.concat(Arrays.stream(a).boxed(), Arrays.stream(b).boxed()).sorted().toArray();
		System.out.println(Arrays.toString(sort));
	}

}

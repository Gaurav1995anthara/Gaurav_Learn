package practice_j8_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Concatinate_two_string_array_and_remove_duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] a = {"cat","dog","pig"};
		String[] b = {"orage","dog","cat","apple"};
		
		Object[] c = Stream.concat(Arrays.stream(a), Arrays.stream(b))
		.distinct().toArray();
		
		System.out.println(Arrays.toString(c));
		
		//============================
		
		List<String> a1 = Arrays.asList("cat","dog","pig");
		List<String> b1 =Arrays.asList("orage","dog","cat","apple");
		
		List<String> ans = Stream.concat(a1.stream(), b1.stream()).distinct().collect(Collectors.toList());
		System.out.println(ans);
	}

}

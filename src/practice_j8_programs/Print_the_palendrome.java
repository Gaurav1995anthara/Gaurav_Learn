package practice_j8_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Print_the_palendrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] ca = {"nitin","bob","canara","south","jpj","dumb","b"};
		
		Arrays.stream(ca)
		.filter(c -> c.equals(new StringBuffer(c).reverse().toString()))
		.forEach(i -> System.out.println(i));
		
		//==================================
		
		List<String> list = Arrays.asList("nitin","bob","canara","south","jpj","dumb","b");
		
		List<String> ans = list.stream().filter(c -> c.equals(new StringBuffer(c).reverse().toString()))
		.collect(Collectors.toList());
		
		System.out.println(ans);
	}

}

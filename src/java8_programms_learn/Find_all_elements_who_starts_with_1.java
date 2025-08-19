package java8_programms_learn;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Find_all_elements_who_starts_with_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {23,45,33,12,91,00,10,1};
		
		List<String> ans =  Arrays.stream(a).boxed().map(i -> i.toString()).filter(i -> i.startsWith("1")).collect(Collectors.toList());
		
		System.out.println(ans);
	}

}

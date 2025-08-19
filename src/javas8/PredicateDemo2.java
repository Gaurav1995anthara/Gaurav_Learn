package javas8;

import java.util.Arrays;
import java.util.List;

public class PredicateDemo2 {

	public static void main(String[] args) {
		

		List<Integer> list1 = Arrays.asList(10,21,30,41,50);
		
		list1.stream().filter(t -> t %2 ==0).forEach(t2 -> System.out.println("print : " + t2));
		
		
	}

}

package javas8;

import java.util.function.Predicate;

public class PredicateDemo1 {

	public static void main(String[] args) {
		
		Predicate<Integer> predicate = t -> t%2 == 0;
		
		boolean ans = predicate.test(5);
		
		System.out.println(ans);
	}

}

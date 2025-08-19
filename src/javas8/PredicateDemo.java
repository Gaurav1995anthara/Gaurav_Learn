package javas8;

import java.util.function.Predicate;

public class PredicateDemo {

	public static void main(String[] args) {
		
		
		Predicate<Integer> predicate = (t) -> {
			if(t%2 == 0) {
				return true;
			}else {
				return false;
			}
		};
		
		boolean ans = predicate.test(5);
		
		System.out.println(ans);

	}

}

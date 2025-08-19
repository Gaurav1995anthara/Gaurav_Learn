package javas8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Sorting_j8 {

	public static void main(String[] args) {
		
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(30);
		a.add(12);
		a.add(42);
		a.add(18);
		
		System.out.println("traditional way");
		
		Collections.sort(a);
		System.out.println(a);
		Collections.reverse(a);
		System.out.println(a);
		
		
		System.out.println("using streams");
		
		a.stream().sorted().forEach(s -> System.out.println(s));
		
		a.stream().sorted(Comparator.reverseOrder()).forEach(s -> System.out.println(s));

	}

}

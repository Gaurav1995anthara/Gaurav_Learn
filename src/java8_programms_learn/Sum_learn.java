package java8_programms_learn;

import java.util.ArrayList;
import java.util.Optional;

public class Sum_learn {

	public static void main(String[] args) {


		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(30);
		a.add(12);
		a.add(42);
		a.add(18);
		
		int ans = a.stream().mapToInt(i -> i).sum();
		System.out.println(ans);
			
		int summ = a.stream().reduce(0, (c,d)-> c + d);
		System.out.println(summ);
		
		int sums = a.stream().reduce(Integer::sum).get();
		System.out.println(sums);
		
		//------------------------------------------------------
		
		long count = a.stream().map(j -> j).count();
		System.out.println(count);
		
		
		int max =  a.stream().mapToInt(i -> i).max().getAsInt();
		System.out.println(max);
		
		

	}

}

package java8_programms_learn;

import java.util.Arrays;
import java.util.List;

public class LongestString_learn {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("gaurav","selenium","lean","ravivarma","jaya");
		
		String longest = names.stream().reduce((a,b) -> a.length() > b.length() ? a : b).get();
		
		System.out.println(longest);
		
		
		String c[] = {"gaurav","selenium","lean","ravivarma","jaya"};
		
		String ans = Arrays.stream(c).reduce((a,b) -> a.length() > b.length() ? a : b).get();
		System.out.println(ans);
		
		
		String anss = Arrays.stream(c).max((a,b) -> Integer.compare(a.length(), b.length())).get();
		System.out.println(anss);
		
		// find the shortest string
		
		String ansss = Arrays.stream(c).min((a,b) -> Integer.compare(a.length(), b.length())).get();
		System.out.println(ansss);
	}
	

}

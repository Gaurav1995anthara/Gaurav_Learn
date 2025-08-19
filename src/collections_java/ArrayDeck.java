package collections_java;

import java.util.ArrayDeque;

public class ArrayDeck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayDeque<String> ad = new ArrayDeque<String>();
		
		/*
		ad.add("a");
		ad.add("k");
		ad.add("s");
		ad.add("b");
		ad.add("l");
		
		System.out.println(ad);
		
		ad.remove();
		System.out.println(ad);
		
		ad.remove();
		System.out.println(ad);
		
		ad.pop();
		System.out.println(ad);
		
		ad.pop();
		System.out.println(ad);
		*/
		
		ad.push("a");
		ad.push("k");
		ad.push("s");
		ad.push("b");
		ad.push("l");
		
		System.out.println(ad);
		
		ad.pop();
		System.out.println(ad);
		
		ad.pop();
		System.out.println(ad);
		
		ad.pop();
		System.out.println(ad);
	}

}

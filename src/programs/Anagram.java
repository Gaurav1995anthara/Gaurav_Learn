package programs;

import java.util.Arrays;

public class Anagram {
	
	public static boolean ana(String a,String b) {
		
		if(a.length()!=b.length()) {
			System.out.println("Not anagram");
			return false;
		}else {
			
			char c[] = a.toCharArray();
			char d[] = b.toCharArray();
			
			Arrays.sort(c);
			Arrays.sort(d);
			
			System.out.println(c);
			System.out.println(d);
			
		//	String g = new String(c);
        //    String k = new String(d);
			
			return String.valueOf(c).equals(String.valueOf(d));
			
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "geeks";
		String b = "kegse";
		
		boolean res = ana(a,b);
		System.out.println(res);
	}

}

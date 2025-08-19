package programs;

import java.util.regex.Pattern;

public class Vowels_Cons {

	public static void VC(String a) {
		
		char c[] = a.toCharArray();
		String reg = "[aeiouAEIOU]";
		
		int vowels=0;
		int consonts=0;
		
		for(int i=0;i<c.length;i++) {
			
		//	if(reg.contains(String.valueOf(c[i])))
			if(Pattern.matches(reg, String.valueOf(c[i])))
			{
				
				vowels ++;
			}else {
				consonts++;
			}
		}
		
		System.out.println("vowels --" + vowels);
		System.out.println("cons --" + consonts);
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gauravi";
		VC(a);
	}

}

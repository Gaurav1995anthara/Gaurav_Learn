package programs;

public class String_is_palendrome {

	public static boolean pal(String a) {
		
		char[] s = a.toCharArray();
		
		int j = a.length()-1;
		
		for(int i=0; i<s.length/2; i++) {
			
			if(s[i] != s[j]) {
				return false;
			}else {
				j--;
			}
		}
		
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "nitin";
		
		boolean ans = pal(a);
		System.out.println(ans);
	}

}

package programs;

public class Reverse_entire_string_17th_tuesday {

	public static String reverse(String a) {
	
		StringBuffer bf = new StringBuffer();
		
		for(int i = a.length()-1;i >=0; i--) {
			bf.append(a.charAt(i));
		}
		
		return bf.toString();
	}
	public static void main(String[] args) {
		
		String a = "gaurav is running";
		String ans = reverse(a);
		System.out.println(ans);
	}

}

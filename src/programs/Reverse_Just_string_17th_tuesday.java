package programs;

public class Reverse_Just_string_17th_tuesday {

	public static String reverse(String a) {
		
		String b[] = a.split("\\s+");
		StringBuffer s = new StringBuffer();
		
		for(int i=b.length-1;i>=0;i--) {
			s = s.append(b[i] + " ");
		}
		
		return s.toString();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		String ans = reverse(a);
		System.out.println(ans.trim());
	}

}

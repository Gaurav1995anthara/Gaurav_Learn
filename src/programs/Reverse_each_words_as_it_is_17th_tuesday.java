package programs;

public class Reverse_each_words_as_it_is_17th_tuesday {

	public static String reverse(String a) {
		
		String b[] = a.split("\\s+");
		StringBuffer s = new StringBuffer();
		
		for(String i : b) {
			StringBuffer rev = new StringBuffer(i);
			s.append(rev.reverse()).append(" ");
		}
		
		return s.toString().trim();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		String ans = reverse(a);
		System.out.println(ans);
	}

}

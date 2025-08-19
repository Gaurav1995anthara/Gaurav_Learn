package programs;

public class Reverse_using_reverse_method {

	public static String rev(String a) {
		
		String b[] = a.split("\\s++");
		
		StringBuffer res = new StringBuffer();
		
		for(int i=0;i<b.length;i++) {
			
			StringBuffer buf = new StringBuffer(String.valueOf(b[i]));
			
			res = res.append(buf.reverse()).append(" ");
		}
		
		return res.toString();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		String ans = rev(a);
		System.out.println(ans.trim());
	}

}

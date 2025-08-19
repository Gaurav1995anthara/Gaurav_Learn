package programs;

public class Rev_each_word_in_a_String {

	public static String rev(String a) {
		
		String b[] = a.split("\\s+");
		
		StringBuffer s = new StringBuffer();
		
		for(int i=0;i<b.length;i++) {
			char k[] = b[i].toCharArray();
			for(int j=k.length-1;j>=0;j--) {
				
				s = s.append(k[j]);
			}
			if(i!= b.length-1) {
			s.append(" ");
			}
		}
		
		return s.toString();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		String ans = rev(a);
		System.out.println("--"+ans+"--");
	}

}

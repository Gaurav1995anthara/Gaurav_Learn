package programs;

public class Remove_whiteSpaces_in_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gau#%rav*    i!s a         ru&@nning";
		
		a = a.replaceAll("[^a-zA-Z0-9 ]", "").replaceAll("\\s+", " ");
		
		System.out.println(a);
		
		/*
		a = a.replaceAll("\\s+", " ");
		StringBuffer buff = new StringBuffer();
		for(int i=0;i<a.length();i++) {
			
			if(Character.isLetterOrDigit(a.charAt(i))) {
				
				buff = buff.append(a.charAt(i));
			}
		}
		
		String ans = buff.toString();
		System.out.println(ans);
		
		*/
	}

}

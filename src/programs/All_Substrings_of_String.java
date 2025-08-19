package programs;

public class All_Substrings_of_String {

	public static void findall(String a) {
		
		int n = a.length();
		String ans = null;
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<=n;j++) {
				ans =  a.substring(i, j);
				System.out.println(ans);
			}
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abcd";
		findall(a);
	}

}

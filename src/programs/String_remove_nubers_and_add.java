package programs;

public class String_remove_nubers_and_add {

	public static int num(String a) {
		
		char c[] = a.toCharArray();
		int sum = 0;
		
		for(int i=0;i<c.length;i++) {
			
			if(Character.isDigit(c[i])) {
				sum = sum + Integer.parseInt(String.valueOf(c[i]));
			}
		}
		
		return sum;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "ga6ur39van1vit0h9";
		int ans = num(a);
		System.out.println(ans);
	}
	
}



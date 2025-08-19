package programs;

public class Move_zeros_to_end {

	public static int[] moveZero(int[] a) {
		
		int j=0;
		int temp;
		for(int i=1;i<a.length;i++) {
			
			while(a[i]!=0) {
				
				temp = a[i];
				a[i] = a[j];
				a[j] = temp;
				j++;
				
			}
		}
		
		return a;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {7, 0, 1, 0, 3, 12, 0};
		moveZero(a);
		 for (int i = 0; i < a.length; i++) {
	            System.out.print(a[i] + " ");
	}
	// 0 1 0 3 12
	// 1 0 0 3 12
	// 1 3 0 0 12
	// 1 3 12 0 0
	}
}

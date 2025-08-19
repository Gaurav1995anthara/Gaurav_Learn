package basic;

import java.util.Arrays;

public class Non_Premitive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {10,20,30};
		
		int b[] = a;
		
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		
		b[0] = 100;
		
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
	}

}

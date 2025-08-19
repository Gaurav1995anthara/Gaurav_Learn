package programs;

public class Second_largest_element_in_array_16th_monday {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer a[] = {45, 51, 28, 75, 49, 42};
		
		int largest = Integer.MIN_VALUE;
		int secondlargest = Integer.MIN_VALUE;
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i] > largest) {
				secondlargest = largest;
				largest = a[i];
			}else if (a[i] > secondlargest && a[i] < largest) {
				secondlargest = a[i];
			}
		}
		
		System.out.println(secondlargest);
	}

}

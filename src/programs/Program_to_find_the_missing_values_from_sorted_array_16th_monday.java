package programs;

import java.util.ArrayList;

public class Program_to_find_the_missing_values_from_sorted_array_16th_monday {

	/*
	public static void printMissingElements(int arr[], int N) {
		int cnt = 0;
		for (int i = arr[0]; i <= arr[N - 1]; i++) {

			if (arr[cnt] == i) {

				cnt++;
			} else {
				System.out.print(i + " ");
			}
		}
	}
  */
	
	public static void missing(int[] arr) {
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		
		
		for(int i=0; i<arr.length-1;i++) {
			
			int diff = arr[i+1] - arr[i];
			
			if(diff>1) {
				
				for(int j=1;j<diff;j++) {
					al.add(arr[i]+j);
				}
			}
		}
		
		System.out.println(al);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 6, 7, 10, 11, 13 };
		//int N = arr.length;
		//printMissingElements(arr, N);
		
		
		
		missing(arr);
	}

}

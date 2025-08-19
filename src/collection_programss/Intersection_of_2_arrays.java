package collection_programss;

import java.util.HashSet;

public class Intersection_of_2_arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr1[] = {1,3,5,7,9,3};
		int arr2[] = {1,2,3,4,5,8,9,1,4};
		
		HashSet<Integer> hs1 = new HashSet<Integer>();
		HashSet<Integer> hs2 = new HashSet<Integer>();
		
		for(int i=0;i<arr1.length;i++) {
			hs1.add(arr1[i]);
		}
		
		for(int j=0;j<arr2.length;j++) {
			hs2.add(arr2[j]);
		}
		
		hs1.retainAll(hs2);
		System.out.println(hs1);
	}

}

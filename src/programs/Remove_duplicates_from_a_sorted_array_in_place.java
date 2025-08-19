package programs;

public class Remove_duplicates_from_a_sorted_array_in_place {

	public static int dup(int[] nums) {
		
		
	        int j = 1; 

	        
	        for (int i = 1; i < nums.length; i++) {
	            if (nums[i] != nums[i - 1]) {
	                nums[j] = nums[i]; 
	                j++; 
	            }
	        }

	        return j; 
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] nums = {1,1, 2, 2, 3, 4, 4, 5};
		 int newLength = dup(nums);

	       
	        System.out.println("Array without duplicates:");
	        for (int i = 0; i < newLength; i++) {
	            System.out.print(nums[i] + " ");
		 
		 
	}

	}
}

/*
 *  int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};
		
		ArrayList<Integer> res = new ArrayList<Integer>();
		
		for (int i=0;i<arr.length;i++)
		{
			if(!res.contains(arr[i]))
				res.add(arr[i]);
		}
		
		System.out.println("Res : " + res);
	}
	*/

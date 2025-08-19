package collection_programss;

import java.util.HashMap;
import java.util.Map;

public class Frequency_that_appears_more_than_n_div_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int nums[] = {1,2};     //{1,3,2,5,1,3,1,5,1};
		int freq = nums.length/3;
		
		Map<Integer,Integer> mp = new HashMap<Integer,Integer>();
				
		for(int i : nums) {			
			if(!mp.containsKey(i)) {
				mp.put(i, 1);
			}else {
				mp.put(i, mp.get(i)+1);
			}
		}
		
		for(Map.Entry<Integer, Integer> j : mp.entrySet()) {
			
			if(j.getValue() > freq) {
				System.out.println(j.getKey() + "--->" + j.getValue());
			}
		}
	}

}

package programs;

import java.util.LinkedHashMap;
import java.util.Map;

public class Find_each_occurance_of_word_in_string {

	public static void occ(String s) {
		
		String ar[] = s.split("\\s+");
		
		LinkedHashMap<String,Integer> lhm = new LinkedHashMap<String,Integer>();
		
		for(String i : ar) {
			if(!lhm.containsKey(i)) {
				lhm.put(i, 1);
			}else {
				lhm.put(i, lhm.get(i)+1);
			}
		}
		
		for(Map.Entry<String, Integer> val : lhm.entrySet()) {			
			System.out.println(val.getKey() + "---->" + val.getValue());
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "gaurav is running in the park is gaurav also running gaurav no";
		occ(s);
	}

}

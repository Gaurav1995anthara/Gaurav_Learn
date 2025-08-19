package programs;

import java.util.LinkedHashMap;
import java.util.Map;

public class Program_to_count_no_of_words_using_hashMap_17th_tuesday {

	public static void countwords(String a) {
		
		String b[] = a.split("\\s+");
		LinkedHashMap<String,Integer> hm = new LinkedHashMap<String,Integer>();
		
		for(String i : b) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, hm.getOrDefault(i, 0)+1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		for(Map.Entry<String, Integer> entry  : hm.entrySet()) {
			
			System.out.println(entry.getKey() + "---" + entry.getValue());
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "hello world hello gaurav is running world gaurav hello";
		countwords(str);
	}

}

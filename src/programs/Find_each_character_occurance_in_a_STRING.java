package programs;

import java.util.LinkedHashMap;
import java.util.Map;

public class Find_each_character_occurance_in_a_STRING {

	public static void occ(String s) {
		
		s = s.replaceAll(" ", "");
		LinkedHashMap<Character,Integer> lhm = new LinkedHashMap<Character,Integer>();
		for(Character i : s.toCharArray()) {			
			if(!lhm.containsKey(i)) {
				lhm.put(i, 1);
			}else {
				lhm.put(i, lhm.get(i)+1);
			}
		}
		
		for(Map.Entry<Character, Integer> val : lhm.entrySet()) {			
			System.out.println(val.getKey() + "---->" + val.getValue());
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "gaurav is running";
		occ(s);
	}

}

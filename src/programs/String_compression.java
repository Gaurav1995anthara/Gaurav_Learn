package programs;

import java.util.LinkedHashMap;
import java.util.Map;

public class String_compression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String ar = "aaabbcc";
		
		LinkedHashMap<Character,Integer> hs = new LinkedHashMap<Character,Integer>();
		
		for(Character i : ar.toCharArray()) {
			
			if(!hs.containsKey(i)) {
				hs.put(i, 1);
			}else {
				hs.put(i, hs.get(i)+1);
			}
		}
		
		StringBuffer ss = new StringBuffer();
		
		for(Map.Entry<Character, Integer> k : hs.entrySet()) {
			
			ss = ss.append(k.getKey()).append(k.getValue());
		}
		
		System.out.println(ss.toString());
	}

}

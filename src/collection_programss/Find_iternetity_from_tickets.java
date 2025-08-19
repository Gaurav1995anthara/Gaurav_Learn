package collection_programss;

import java.util.HashMap;

public class Find_iternetity_from_tickets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String start = null;
		HashMap<String,String> hm = new HashMap<String,String>();
		hm.put("chennai", "bangaluru");
		hm.put("Mumbai", "Delhi");
		hm.put("Goa", "chennai");
		hm.put("Delhi", "Goa");
		
		HashMap<String,String> rev = new HashMap<String,String>();
		
		for(String key : hm.keySet()) {
			rev.put(rev.get(key), key);
		}
		
		for(String key : hm.keySet()) {
			if(!rev.containsKey(key)) {
				 start = key;
			}
		}
		
		while(hm.containsKey(start)) {
			System.out.println(start);
			start = hm.get(start);
		}
		System.out.println(start);
		
	}

}

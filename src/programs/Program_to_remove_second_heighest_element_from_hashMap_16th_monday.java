package programs;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

public class Program_to_remove_second_heighest_element_from_hashMap_16th_monday {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Character,Integer> hm = new HashMap<Character,Integer>();
		hm.put('A', 10);
		hm.put('B', 5);
		hm.put('C', 30);
		hm.put('D', 50);
		hm.put('E', 20);
			
		Collection<Integer> values = hm.values();
		
		TreeSet<Integer> tr = new TreeSet<Integer>(Collections.reverseOrder());
		tr.addAll(values);
		
		Iterator<Integer> itr = tr.iterator();
		itr.next();
		int secondvalue = itr.next();
		Character keyvalue = null;
		for( Map.Entry<Character, Integer>  entry  :  hm.entrySet()) {
			if(entry.getValue() == secondvalue) {
				keyvalue = entry.getKey();
			}
		}
		
		if(keyvalue!=null) {
			hm.remove(keyvalue);
		}
		
		System.out.println(hm);
	}

}

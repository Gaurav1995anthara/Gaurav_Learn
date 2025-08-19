package javas8;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Sorting_map_j8 {

	public static void main(String[] args) {
	
		HashMap<Integer,String> mp = new HashMap<Integer,String>();
		mp.put(11, "gv");
		mp.put(7, "kv");
		mp.put(12, "sv");
		
		
		mp.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(t -> System.out.println(t.getKey() + ":" + t.getValue()));

	}

}

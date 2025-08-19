package collection_programss;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class TreeMaps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TreeMap<Integer,String> tm = new TreeMap<Integer,String>();
		tm.put(3000, "gvs");
		tm.put(1000, "lss");
		tm.put(2000, "bfs");
		tm.put(6000, "omn");
		tm.put(760, "jass");
		
		Collections.binarySearch(null, null, null)
		
		System.out.println(tm.ceilingEntry(1200));  // prints next nearest key and value
		System.out.println(tm.ceilingKey(960)); // prints next nearest key
		System.out.println(tm.floorEntry(1200));   // prints previous nearest key and value
		
		System.out.println(tm.higherEntry(1000));  // prints next nearest key and value
		System.out.println(tm.lowerEntry(1000));  // prints previous nearest key and value
		
		System.out.println(tm.descendingKeySet()); // print reverse order of key
		System.out.println(tm.descendingMap()); // print reverse order of key and value
			
		System.out.println(tm.firstEntry());  // prints first sorted key and value
		System.out.println(tm.lastEntry()); // prints last sorted key and  value
		
	//	System.out.println(tm.pollFirstEntry()); // removes first sorted key and value from tree
	//	System.out.println(tm.pollLastEntry()); // removes last sorted key and value from tree
		
		System.out.println(tm.headMap(3000)); // prints all previous key and value
		System.out.println(tm.tailMap(1000)); // prints all next key and value
		
		
		
		for(Map.Entry<Integer, String> it :  tm.entrySet()) {   // just loop
			
			System.out.println(it.getKey() + "----" + it.getValue());
		}
		
		
		
		
		
		
	}

}

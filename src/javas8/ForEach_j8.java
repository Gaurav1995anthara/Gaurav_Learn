package javas8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ForEach_j8 {

	public static void main(String[] args) {
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("gv1");
		a.add("pk2");
		a.add("sk3");
		a.add("lp4");
		
		System.out.println("traditional type");
		
		for(String i : a) {
			System.out.println(i);
		}

		System.out.println("using stream");
		
		a.stream().forEach((t) -> System.out.println(t));
		
		
		System.out.println("Map");
		
		HashMap<Integer,String> mp = new HashMap<Integer,String>();
		mp.put(1, "gv");
		mp.put(2, "kv");
		mp.put(3, "sv");
		
		System.out.println("traditional type");
		
		mp.forEach((key,value)-> System.out.println(key + "-" + value));
		
		System.out.println("traditional type");
		
		for(Map.Entry<Integer, String> j : mp.entrySet()) {
			System.out.println(j.getKey() + "-" + j.getValue());
		}
		
		System.out.println("using stream");
		
		mp.entrySet().stream().forEach((k) -> System.out.println(k.getKey() + ":" + k.getValue()));
	}

}

package am_base;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class KIJ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<String,String> hm = new HashMap<String,String>();
		hm.put(null, "value1111");
		hm.put(null, "value2222");
		hm.put("gv", null);
		hm.put("kvv", null);
		System.out.println(hm);
		
		
		Map<String, String> syncMap = Collections.synchronizedMap(new HashMap<>());
		syncMap.put(null, "value1");
		syncMap.put(null, "value2");
		
		System.out.println(syncMap);
	}

}

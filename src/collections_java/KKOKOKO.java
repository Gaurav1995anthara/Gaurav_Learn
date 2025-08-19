package collections_java;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class KKOKOKO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Object> ip = Collections.synchronizedList(new ArrayList<>());
		ip.add(10);
		ip.add(20);
		ip.add(30);
		
		
	synchronized(ip){
			
			Iterator itr = ip.iterator();
			
			while(itr.hasNext()) {
				
				itr.next();
				ip.add(100);
				
			}
		}
		
	}

}

package collections_java;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> arr = Collections.synchronizedList(new ArrayList<>());
		arr.add(10);
		arr.add(20);
		arr.add(30);
		arr.add(40);
		
		
		synchronized(arr){
			
			
			
		}
		
		
		CopyOnWriteArrayList<Integer> cp = new CopyOnWriteArrayList<>();
		cp.add(10);
		cp.add(20);
		cp.add(30);
		cp.add(40);
		cp.add(50);
		
		// 10 20 30 40 50
		
		Iterator itr = cp.iterator();
		
		while(itr.hasNext()) {
			itr.next();
			cp.add(200);
		}
		
		ConcurrentHashMap<Integer,Integer> itt = new ConcurrentHashMap<>();
		itt.put(20, 30);
		
		System.out.println(itt);
	}

}

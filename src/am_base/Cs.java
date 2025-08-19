package am_base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;



public class Cs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> ar = Collections.synchronizedList(new ArrayList<Integer>());		
		ar.add(1);
		ar.add(2);
		ar.add(3);
		
		
		synchronized (ar)  {
		Iterator<Integer> itr = ar.iterator();
		while(itr.hasNext()) {
			itr.next();
		}
		}
		
		
		LinkedList<String> ls = new LinkedList<String>();
		ls.add("gv");
		ls.add("gv1");
		ls.add("gv2");
		
		System.out.println(ls.get(2));
		
		HashSet<Integer> hs = new HashSet<Integer>();
	}

}

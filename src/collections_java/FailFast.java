package collections_java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailFast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> ar = new ArrayList<Integer>();
		ar.add(10);
		ar.add(2);
		ar.add(20);
		ar.add(30);
		
		
		Iterator<Integer> itr = ar.iterator();
		while(itr.hasNext()) {
			Integer ans = itr.next();
			System.out.println(ans);
			if(!ar.contains("40")) {
				ar.add(40);
			}
		}
		
		System.out.println(ar);
	}

}

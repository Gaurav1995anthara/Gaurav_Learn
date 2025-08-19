package strings_learn;

import java.util.LinkedList;

public class Tryyy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	 
			//ArrayList<Integer> al = new ArrayList<Integer>(List.of(7, 0, 1, 0, 3, 12, 0));
			int[] al = {7, 0, 1, 0, 3, 12, 0};
			
			//System.out.println("List : " + al.toString());
			
			//LinkedList<Integer> res = new LinkedList<Integer>();
			LinkedList<Integer> res = new LinkedList<Integer>();
			
		
			
			for(int i=al.length-1;i>=0;i--) {
				
				if(al[i] == 0) {
					res.addLast(al[i]);
				}else {
					res.addFirst(al[i]);
				}
			}
			
			
			System.out.println("result : " + res);
		
	 
	
	}

}

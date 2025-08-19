package javas8;

import java.util.Arrays;
import java.util.List;

public class ConsumerDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list1 = Arrays.asList(10,20,30,40,50);
		
		list1.stream().forEach(t2 -> System.out.println("print : " + t2));
		
	}

}

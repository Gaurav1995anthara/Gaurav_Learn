package javas8;

import java.util.Arrays;
import java.util.List;

public class SupplierDemo1 {

	public static void main(String[] args) {
		
		List<String> list1 = Arrays.asList();
		
		String ans = list1.stream().findAny().orElseGet(() -> "hello java");
		System.out.println(ans);
	}

}

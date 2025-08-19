package javas8;

import java.util.function.Supplier;

public class SupplierDemo {

	public static void main(String[] args) {
		
		Supplier<String> supplier = () -> {
		
			return "hello java";
		};
		

		System.out.println(supplier.get());
	}

}

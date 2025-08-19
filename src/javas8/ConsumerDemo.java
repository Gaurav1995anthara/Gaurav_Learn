package javas8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {

	public static void main(String[] args) {
		
		
		Consumer<Integer> consumer = (t) -> {
			System.out.println("print : " + t);
		};

		consumer.accept(100);
			
		
	}

}

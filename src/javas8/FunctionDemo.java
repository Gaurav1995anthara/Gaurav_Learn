package javas8;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class FunctionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Function<Integer,Integer> fun = (e) -> e + 30;
		System.out.println(fun.apply(10));
		
		// here unary internally takes one input value and same return value
		UnaryOperator<Integer> fun1 = (e) -> e + 30;
		System.out.println(fun1.apply(10));
		
		
		
		BiFunction<Integer,Integer,Integer> bifun = (i,j)-> i+j;
		System.out.println(bifun.apply(10, 100));
		
		
		// here Binary internally takes two input value and same return value
		BinaryOperator<Integer> bo = (i,j)-> i+j;
		System.out.println(bo.apply(10, 100));
		
		
		//==============================================================
		
		BiConsumer<Integer, Integer> bicon = (i,j) -> {
			
			if(i+j>5) {
				System.out.println("correct");
			}else {
				System.out.println("not corredct");
			}
		};
		bicon.accept(10, 40);
	}

}

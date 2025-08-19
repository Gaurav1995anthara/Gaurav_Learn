package javas8;
interface Param {
	
	public void sum(int input);
}
public class FInterface_parameter {

	public static void main(String[] args) {
		
	Param param = 	(input) -> System.out.println("the sum is :	" + input);
		

		param.sum(10);	
	}

}

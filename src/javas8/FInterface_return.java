package javas8;

interface WithReturn{
	
	public int sub(int i1, int i2);
}
public class FInterface_return {

	public static void main(String[] args) {
	
		WithReturn withreturn = (i1,i2) -> {
			
			if(i2<i1) {
				throw new RuntimeException();
			}else {
				return i2-i1;
			}
		};

		int ans = withreturn.sub(10, 20);
		System.out.println(ans);
	}

}

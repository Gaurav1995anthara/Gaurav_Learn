package constructors;
final class Parent_final{
	
	Parent_final(){
		System.out.println("parent-default- const");
	}
	
	Parent_final(int a, int b){
		System.out.println("parent- para - const");
		}
}
public class Final_const {
	Final_const(){
		System.out.println("child - const");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Final_const f = new Final_const();
	}

}

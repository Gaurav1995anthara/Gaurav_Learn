package constructors;
class ParentContsss{
	
	public String a;
	ParentContsss(){
		System.out.println("ppppppp");
	}
	 ParentContsss(String a){
		this.a = a;
	}
	
	 public void adds() {
		 System.out.println(" ia m abs");
	 }
	
	
}

class Pj extends ParentContsss{

	Pj(){
		System.out.println("ccccccccc");
	}
	Pj(String a) {
		super(a);
	}
	
	public void add() {
	
		System.out.println(s);
	}
	
}
public class SingleClass extends Pj{

	 SingleClass(String a){
		this("gv","av");
		System.out.println("no areg 123");
		
	}
	 
	 SingleClass(String a, String b){
			
			System.out.println("no areg 678");
			
		}
	
	 public void sub() {
		
		 super.add();
		 System.out.println(s);
		 
	 }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SingleClass v = new SingleClass("gaurav");
		v.add();
		v.sub();
		
		
	}

}

package basic;

public class Stu {

	String name;
	int age;
	static final String company = "OT";
	final int num = 0;
	int b;
	
	public  void studentInfo(String name, int age) {
		
		int z = 100;
		
		this.name = name;
		this.age = age;
		System.out.println(name + "--->" + age + "---->" + company);
		
		b = 50;
		
		System.out.println(50);
		
	}
	
	public void sub() {
		
		b = 100;
		System.out.println(b);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stu u = new Stu();
		u.studentInfo("gv", 29);
		u.studentInfo("Anv", 25);
		u.studentInfo("aps", 28);
	}

}

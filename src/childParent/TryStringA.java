package childParent;

public class TryStringA {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuffer sb1 = new StringBuffer("Hello");
		StringBuffer sb2 = new StringBuffer("Hellow");
		StringBuffer sb3 = sb1;
		System.out.println(sb3);  //hello
		System.out.println(sb1); //hello
		System.out.println(sb3 = sb1);  //hello
		System.out.println(sb1 = sb2);  //hellow
		System.out.println(sb1);   //hellow
		
		System.out.println(sb1);   //hellow
		System.out.println(sb3);  //hello
		
		System.out.println("------------------------");
		
		
		String s1 = "Hello";
		String s2 = "Hellow";

		s1.concat(s2);   //hellohellow
		s1 = s1.concat(s2);   // s1 = hellohellow
		System.out.println(s1); //hellohellow
		System.out.println(s1.concat(s2));   //hellohellowhellow
		System.out.println("---------------------");
		
		String ss = "hello";
		String ss1 = new String("hello");
		
		System.out.println(ss.equals(ss1));   // true
		System.out.println(ss==ss1); // false

		String sq = "gaurav";
		StringBuffer sss = new StringBuffer("gaurav");
		System.out.println(sq.contentEquals(sss));
		

      //  System.out.println(sq==sbq); 
		
}
}

package strings_learn;

public class Strings_con {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "gv";
		String b = "gv";
		String c = "kv";
		
		String d = new String("gv");
		String e = new String("pp");
		String f = new String("pp");
		String g = new String("kv");
		
		System.out.println(a == b);
		System.out.println(a.equals(b));
		
		System.out.println(a == c);
		System.out.println(a.equals(c));
		
		System.out.println(a == d);
		System.out.println(a.equals(d));
		
		System.out.println(d == e);
		System.out.println(d.equals(e));
		
		System.out.println(e == f);
		System.out.println(e.equals(f));
		
		System.out.println(c == g);
		System.out.println(c.equals(g));

	}

}

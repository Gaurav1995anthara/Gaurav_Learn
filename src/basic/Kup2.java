package basic;

public class Kup2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	Kup1 ks = new Kup1();
	//	Kup1 k = Kup1.createObject();
	//	Kup1 k1 = Kup1.createObject();
		
		  Singleton obj1 = Singleton.getInstance(); // Object created
	      Singleton obj2 = Singleton.getInstance(); // Same object returned

	        System.out.println(obj1 == obj2); // true (both are the same object)
		 
	}

}

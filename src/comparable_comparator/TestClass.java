package comparable_comparator;

import java.util.ArrayList;
import java.util.Collections;

public class TestClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Emp> ar = new ArrayList<Emp>();
		ar.add(new Emp(29,"gvs",3000));
		ar.add(new Emp(39,"aks",4500));
		ar.add(new Emp(5,"zaps",40));
		ar.add(new Emp(19,"kpls",97383));
		ar.add(new Emp(13,"vs",300));
		
		System.out.println(ar);
		
		Collections.sort(ar, new NameComp());
		
		System.out.println(ar);
	}

}

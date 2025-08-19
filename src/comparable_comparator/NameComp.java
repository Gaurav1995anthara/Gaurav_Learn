package comparable_comparator;

import java.util.Comparator;

public class NameComp implements Comparator<Emp>{

	@Override
	public int compare(Emp o1, Emp o2) {
		// TODO Auto-generated method stub
		return o1.name.compareTo(o2.name);
	}
	
	public int compare1(Emp o1, Emp o2) {
		// TODO Auto-generated method stub
		return o1.salary - o2.salary;
	}

}

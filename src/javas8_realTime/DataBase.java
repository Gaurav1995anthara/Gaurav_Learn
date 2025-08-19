package javas8_realTime;

import java.util.ArrayList;
import java.util.Arrays;

public class DataBase {
	
	public static ArrayList<Employee> DBList() {
		
		ArrayList<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(1,"gv","tax",9000,Arrays.asList("2344","45677")));
		list.add(new Employee(3,"kn","nontax",1000, Arrays.asList("345556","34567654")));
		list.add(new Employee(2,"ov","tax",8000,Arrays.asList("234565","23456543","4565432")));
		list.add(new Employee(1,"pv","nontax",3000, Arrays.asList("2345432","23454","234543","23456543")));
		return list;
		
	}

}

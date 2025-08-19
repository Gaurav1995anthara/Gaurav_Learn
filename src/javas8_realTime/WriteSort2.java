package javas8_realTime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class WriteSort2 {

	public static void main(String[] args) {
		
	ArrayList<Employee> employees2 = DataBase.DBList();
		
		Collections.sort(employees2, 

			(o1, o2) -> {
				return o1.getSalary() - o2.getSalary();
			});
			
		System.out.println(employees2);

	}

}

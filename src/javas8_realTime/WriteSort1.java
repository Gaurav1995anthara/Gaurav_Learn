package javas8_realTime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class WriteSort1 {

	public static void main(String[] args) {
		
		ArrayList<Employee> employees1 = DataBase.DBList();
		
		Collections.sort(employees1, new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				return o1.getSalary() - o2.getSalary();
			}
			
		});

		System.out.println(employees1);

	}

}

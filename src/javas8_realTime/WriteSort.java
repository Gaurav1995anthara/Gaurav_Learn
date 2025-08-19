package javas8_realTime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class WriteSort {

	public static void main(String[] args) {
		
		
		ArrayList<Employee> employees = DataBase.DBList();
		
		Collections.sort(employees, new Comparators());

		System.out.println(employees);
	}

}

class Comparators implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		return o1.getSalary() - o2.getSalary();
		
	}

	
	
}
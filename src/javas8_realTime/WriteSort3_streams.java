package javas8_realTime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class WriteSort3_streams {

	public static void main(String[] args) {
		
		
		DataBase.DBList().stream().sorted((o1,o2)-> o1.getSalary()-o2.getSalary()).forEach(s -> System.out.println(s));
		
		
		DataBase.DBList().stream().sorted(Comparator.comparing(emp -> emp.getSalary())).forEach(System.out::println);
		
		
		DataBase.DBList().stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
	}

}

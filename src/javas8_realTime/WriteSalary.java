package javas8_realTime;

import java.util.stream.Collectors;

public class WriteSalary {

	public static void main(String[] args) {

		System.out.println(DataBase.DBList().stream().filter(emp -> emp.getSalary() > 3000).collect(Collectors.toList()));

		//or
		
		DataBase.DBList().stream().filter(emp -> emp.getSalary() > 3000).forEach(t -> System.out.println(t));
	}

}

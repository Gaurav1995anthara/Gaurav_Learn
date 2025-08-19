package javas8_realTime;

public class AverageSalary {

	public static void main(String[] args) {
		
		
		double avg = DataBase.DBList().stream().filter(emp -> emp.getId() == 1)
		.map(emp -> emp.getSalary())
		.mapToInt(i->i)
		.average().getAsDouble();
		
		System.out.println(avg);
		
		
		// sum
		
		int sum = DataBase.DBList().stream().filter(emp -> emp.getId() == 1)
				.map(emp -> emp.getSalary())
				.mapToInt(i->i)
				.sum();
				
				System.out.println(sum);


	}

}

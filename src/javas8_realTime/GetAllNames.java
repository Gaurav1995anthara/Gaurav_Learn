package javas8_realTime;

import java.util.List;
import java.util.stream.Collectors;

public class GetAllNames {

	public static void main(String[] args) {
		
		List<String> names =  DataBase.DBList().stream().map(i -> i.getName()).collect(Collectors.toList());
		System.out.println(names);
	}

}

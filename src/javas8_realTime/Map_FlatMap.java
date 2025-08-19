package javas8_realTime;

import java.util.List;
import java.util.stream.Collectors;

public class Map_FlatMap {

	public static void main(String[] args) {
		
		// map - 1 : 1
		List<String> names = DataBase.DBList().stream().map(i -> i.getName()).collect(Collectors.toList());
		System.out.println(names);

		// flatMap - 1 : many
		
		List<String> phn = DataBase.DBList().stream().flatMap(j -> j.getPhonenumber().stream()).collect(Collectors.toList());
		System.out.println(phn);
	}

}

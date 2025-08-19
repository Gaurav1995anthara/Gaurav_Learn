package javas8_realTime;

import java.util.ArrayList;

public class ForEach {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> arr = new ArrayList<String>();
		arr.add("gv");
		arr.add("ss");
		arr.add("dddd");
		arr.add("sxwcr");
		
		arr.stream().map(e -> e.toString().toUpperCase()).filter(e -> e.startsWith("D")).forEach(System.out::println);
	}

}

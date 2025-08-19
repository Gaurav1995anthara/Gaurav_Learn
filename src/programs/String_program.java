package programs;

public class String_program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abc ui nn bb ccccc de oq";
		//ab ui n b c d oq
		
		String b[] = a.split("\\s+");
		StringBuilder pw = new StringBuilder();
		for(String word : b) {
			 
			
			 char prev = 0;
			 char[] c = word.toCharArray();
			for(Character s : word.toCharArray()) {
				
				if(s != prev) {
					pw =  pw.append(s);
				}
				
				prev = s;
			}
			
			pw = pw.append(" ");
		}
		
		
		System.out.println(pw.toString());
		
	}

}

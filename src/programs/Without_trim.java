package programs;

public class Without_trim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String a = "   Hi  this   is   a     test    ";
		String res = "";
		String b[] = a.split("\\s+");
		
		
		for (int i=0;i<b.length;i++)
		{
			
			if(b[i] != "")
			{
				res = res + b[i];
				//res.concat(b[i]);
			}
			if(b[i] != "" && (i != b.length - 1))
			{
				res = res + " ";
			}
		}
		
		
		
		System.out.println("----->" + res + "<-----");
		
	}

}

package givennn;

public class Assured {

	public static ReqSpec given() {
		RequestImpl r = new RequestImpl();
		return r;
		//  return new RequestImpl(); // Returning an instance of RequestSpecificationImpl
    }
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	ReqSpec ss = given().baseUriiii(null).headerrrrr(null, null).whennnnnn();
		
		ReqSpec ss = Assured.given();
		ss.baseUriiii(null);
		ss.whennnnnn();
		ss.headerrrrr(null, null);
	}

}

package collections_java;

public class Customer implements Comparable<Customer>{


	private int amount;
	private String customername;
	private int orderID;
	
	public Customer(int orderID, int amount, String customername) {
		
		this.orderID = orderID;
		this.amount = amount;
		this.customername = customername;
	}


	public int getOrderID() {
		return orderID;
	}


	public void setOrderID(int orderID) {
		this.orderID = orderID;
	}


	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}


	public String getCustomername() {
		return customername;
	}


	public void setCustomername(String customername) {
		this.customername = customername;
	}

	
	
	@Override
	public String toString() {
		return "Customer [orderID=" + orderID + ", amount=" + amount + ", customername=" + customername + "]";
	}


	@Override
	public int compareTo(Customer o) {
		return o.orderID < this.orderID ? 1 : -1;
	}
	
	
}

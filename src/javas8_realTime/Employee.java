package javas8_realTime;

import java.util.List;

public class Employee {

	private int id;
	private String name;
	private String catogery;
	private int salary;
	private List<String> phonenumber;
	
	
	
	

	public Employee(int i, String name, String cat, int j, List<String> phonenumber) {
		
		this.setId(i);
		this.setName(name);
		this.setCatogery(cat);
		this.setSalary(j);
		this.setPhonenumber(phonenumber);
	}
	/*
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", catogery=" + catogery + ", salary=" + salary + "]";
	}
	*/
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", catogery=" + catogery + ", salary=" + salary
				+ ", phonenumber=" + phonenumber + "]";
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCatogery() {
		return catogery;
	}
	public void setCatogery(String catogery) {
		this.catogery = catogery;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	public List<String> getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(List<String> phonenumber) {
		this.phonenumber = phonenumber;
	}
}

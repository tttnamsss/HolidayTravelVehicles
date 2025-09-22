package code;

public class Customer {
	
	private int customerid;
	private String name;
	private String address;
	private String phone;
	
	
	public Customer(int id, String name, String add, String phone) {
		this.customerid = id;
		this.name = name;
		this.address = add;
		this.phone = phone;
	}

	public String getinfo() {
		return this.customerid+" "+this.name+" "+this.address+" "+this.phone;
	}
}

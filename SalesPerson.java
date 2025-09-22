package code;

public class SalesPerson {
	private int employeeid;
	private String name;
	private String bd;
	private String address;
	private String dateentry;
	
	public SalesPerson(int id, String name, String bd, String add, String date ) {
		this.employeeid = id;
		this.name = name;
		this.bd = bd;
		this.dateentry = date;
		this.address = add;
	}
	
	public String getinfo() {
		return this.employeeid+" "+this.name+" "+this.bd+" "+this.address+" "+this.dateentry;
	}

}

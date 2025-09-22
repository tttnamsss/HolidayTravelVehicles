package code;

public class Invoice {
	
	private int invoiceid;
	private Customer customer;
	private String tradeinallowance;
	private int price;
	private int taxe;
	private int licensefees;
	
	public Invoice(int id, Customer customer, int price, int taxe, int license, String tradeinallowance) {
		this.invoiceid = id;
		this.customer = customer;
		this.price = price;
		this.taxe = taxe;
		this.licensefees = license;
		this.tradeinallowance = tradeinallowance;
		
	}
	
	public String getinfo() {
		return this.invoiceid+" "+this.customer+" "+this.price+" "+this.taxe+" "+
				this.licensefees+" "+this.tradeinallowance;
	}

}

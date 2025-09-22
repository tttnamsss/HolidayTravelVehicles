package code;

public class Transaction{
	
	private int transactionid;
	private String customersignature;
	private String paymentdate;
	private int price;
	private Invoice invoice;
	
	public Transaction(int id,String sign, String date, int price, Invoice invoice) {
		this.transactionid = id;
		this.customersignature = sign;
		this.paymentdate = date;
		this.price = price;
		this.invoice = invoice;
	}
	
	public String getinfo() {
		return this.transactionid+" "+this.customersignature+" "+this.paymentdate+" "+this.price
				+" "+this.invoice;
	}

}

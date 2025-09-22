package code;

public class Vehicle {
	private String name;
	private int serialno;
	private String model;
	private int year;
	private String manufacturer;
	private int basecost;
	
	public Vehicle(String name, int serial, String model, int year, String make, int cost) {
		this.name = name;
		this.serialno = serial;
		this.model = model;
		this.year = year;
		this.manufacturer = make;
		this.basecost = cost;
	}
	
	public String getmodel() {
		return this.model;
	}
	
	public String getmanufacturer() {
		return this.manufacturer;
	}
	
	public String getInfo() {
        return this.name +" "+this.serialno+" "+this.model+" "+this.year+" "+this.manufacturer
                +" "+this.basecost;
    }
}

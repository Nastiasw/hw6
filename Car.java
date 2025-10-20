public class Car {
	private int id;
	private String brang;
	private String model;
	private int year;
	private String color;
	private double price;
	private String registrationNumber;

	//конструктор 
	public Car (int id, String brang, String model, int year, String color,double price, String registrationNumber) {
		this.id = id;
		this.brand = brand;
		this.model = model;
		this.year = year;
		this.color = color;
		this.price = price;
		this.registrationNumber = registrationNumber
	}

	//геттеры
	public int getId() {
		return id;
	}

	public String getBrand() {
		return brand;
	}

	public String getModel() {
		return model;
	}

	public int getYear() {
		return year;
	}

	public String getColor() {
		return color;
	}

	public double getPrice() {
		return price;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	//сеттеры
	public void setId(int id) {
		this.id = id;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public void  setYear(int year) {
		this.year = year;
	}

	public void setColor(String color) {
		this.color = color;
	}
	public void setPrice(double price) {
		this.price = price;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
}

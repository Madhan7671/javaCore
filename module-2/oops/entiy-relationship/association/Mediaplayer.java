class Mediaplayer{
	private String brand;
	private double price;
	private string make;
	public Mediaplayer(String brand,double price,String make)
	{
		this.brand=brand;
		this.make=make;
		this.price=price;
	}
	public String getBrand()
	{
		return brand;
	}
	public void setBrand(String brand)
	{
		this.brand=brand;
	}
	public String getPrice()
	{
		return price;
	}
	public void setPrice(String price)
	{
		this.price=price;
	}
	public String getMake()
	{
		return make;
	}
	public void setMake(String make)
	{
		this.make=make;
	}
	public void displaymediaplayer()
	{
		System.out.println("mediaplayer details");
		System.out.println("--------------------");
		System.out.println("Brand: "+getBrand());
		System.out.println("Make: "+getMake());
		System.out.println("Price: "+getPrice());
		System.out.println();
	}
}
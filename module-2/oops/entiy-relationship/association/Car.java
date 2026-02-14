class Car{
	private String brand;
	private String color;
	private String make;
	private double price;
	private Engine engine;
	public car(String brand,String color,String make,double price,Engine engine)
	{
		this.brand=brand;
		this.color=color;
		this.make=make;
		this.price=price;
		this.engine=engine;
	}
	//car HAS-A media
	private Mediaplayer media;
	public String getbrand()
	{
		return(brand);
	}
	public String getcolor()
	{
		return(color);
	}
	public String getprice()
	{
		return(price);
	}
	public void setprice(String price)
	{
		this.price=price;
	}
	public void setcolor(String color)
	{
		this.color=color;
	}
	public String getmake()
	{
		return(make);
	}
	public Engine getengine(){
		return engine;
	}
	public Mediaplayer getmediaplayer()
	{
		return media;
	}
	public void setmediaplayer(Mediaplayer media)
	{
		this.media=media;
	}
	public void displayCarinfo()
	{
		System.out.println("car details");
		System.out.println("--------------------");
		System.out.println("Brand: "+getbrand());
		System.out.println("Make: "+getmake());
		System.out.println("Price: "+getprice());
		System.out.println("Color: "+getcolor());
	}
}
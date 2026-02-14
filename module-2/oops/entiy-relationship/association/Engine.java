class Engine{
	private double cc;
	private int hp;
	private int cylindercount;
	public Engine(double cc,int hp,int cylindercount)
	{
		this.cylindercount=cylindercount;
		this.cc=cc;
		this.hp=hp;
	}
	public double getcc()
	{
		return cc;
	}
	public int gethp()
	{
		return hp;
	}
	public int getcylindercount()
	{
		return cylindercount;
	}
	public void displayEngine()
	{
		System.out.println("Engine details");
		System.out.println("--------------------");
		System.out.println("CC: "+getcc());
		System.out.println("Hp: "+gethp());
		System.out.println("cylindercount: "+getcylindercount());
		System.out.println();
	}
}
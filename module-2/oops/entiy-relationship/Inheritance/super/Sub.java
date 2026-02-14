class Sub extends Super{
	public String nsv="Sub";
	public void nsm()
	{
		System.out.println("This is non-static method");
	}
	public void detailsOfSubClass()
	{
		System.out.println(this.nsv);
		this.nsm();
		System.out.println();
	}
	public void detailsOfSuperClass()
	{
		System.out.println(super.nsv);
		super.nsm();
		System.out.println();
	}
}
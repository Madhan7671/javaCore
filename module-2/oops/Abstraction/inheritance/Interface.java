interface Interface{
	public static void sm()
	{
		System.out.println("thisis the static method");
	}
	public default void nsm1()
	{
		System.out.println(" this is the non static method");
	}
	public void nsm2();
}
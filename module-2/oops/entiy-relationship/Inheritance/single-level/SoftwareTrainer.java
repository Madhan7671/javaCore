class SoftwareTrainer extends Employee{
	String designation;
	double salary;
	String role;
	double incentive;
	static String department;
	static String branch;
	static String company;
	static{
		department="software";
	}
	public void task()
	{
		System.out.println("Training the trinees");
	}
	public void reverseKT()
	{
		System.out.println("nothing to say about this");
	}
	public void displayInfo()
	{
		System.out.println("Training Info");
		System.out.println("-------------");
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
	}
}
class SoftwareDeveloper extends Employee{
	String designation;
	double salary;
	String role;
	double incentive;
	static String branch;
	static String department;
	static String company;
	static{
		city="Jalandhar";
		state="Punjab";
		country="India";
		branch="Amritsar";
		department="SoftwareDeveloper";
		company="Capgemini";
	}
	public void reverseKT(){
		System.out.println("Explination about the latest project");
	}

	public void task(){
		System.out.println("Software Development");
	}
	public void employeeInfo(){
		System.out.println("Employee Details");
		System.out.println("ID: "+id);
		System.out.println("Name: "+name);
		System.out.println("MailId: "+mailId);
		System.out.println("Contact Number: "+contactNumber);
		System.out.println("Salary: "+salary);
		System.out.println("Designation: "+designation);
		System.out.println();
	}
}
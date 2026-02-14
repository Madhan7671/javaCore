class employee{
	int id,age,exper;
	long contact;
	long aadhar;
	long uan;
	double salary;
	String name,email,pan,dob,gender,marital,branch,department,reporting,designation,role,city,country,state,insentives,entrytime,logi,logo,shortb,longb,ex,up,task,meet,reve;
	static String company;
	public void displaydetails(){
		System.out.println("Employee details");
		System.out.println("-----------------");
		System.out.println("Identification number: "+id);
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Date of birth: "+dob);
		System.out.println("Gender: "+gender);
		System.out.println("Marital status: "+marital);
		System.out.println("Years of experiance: "+exper);
		System.out.println("designation: "+designation);
		System.out.println("Role: "+role);
		System.out.println("Mail: "+email);
		System.out.println("conatct number: "+contact);
		System.out.println("Aadhaar number: "+aadhar);
		System.out.println("Personal account number: "+pan);
		System.out.println("universal account number: "+uan);
		System.out.println("Salary of the person: "+salary);
		System.out.println("Insentives: "+insentives);
		System.out.println("reporting Manager: "+reporting);
		System.out.println("Company belongs to: "+company);
		System.out.println("Branch belongs to: "+branch);
		System.out.println("Country belongs to: "+country);
		System.out.println("State belongs to: "+state);
		System.out.println("City belongs to: "+city);
	}
	public void entry()
	{
		System.out.println("Entry time of the employee: "+entrytime);
	}
	public void login()
	{
		System.out.println("login time of the employee: "+logi);
	}
	public void longbreak()
	{
		System.out.println("longbreak time of the employee: "+longb);
	}
	public void shortbreak()
	{
		System.out.println("short break time of the employee: "+shortb);
	}
	public void logout()
	{
		System.out.println("log out time of the employee: "+logo);
	}
	public void exit()
	{
		System.out.println("Exit time of the employee: "+ex);
	}
	public void update()
	{
		System.out.println("updates of the employee: "+up);
	}
	public void tasks()
	{
		System.out.println("tasks of the employee: "+task);
	}
	public void reversekt()
	{
		System.out.println("meeting participation of the employee: "+reve);
	}
	public void meeting()
	{
		System.out.println("meetings of the employee: "+meet);
	}
}
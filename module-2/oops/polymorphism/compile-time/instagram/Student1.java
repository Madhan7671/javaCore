class Student1{
	String name,dob,mailid;
	char gender;
	long contactnumber;
	Student1(String name,char gender,String dob)
	{
		super();
		this.name=name;
		this.gender=gender;
		this.dob=dob;
	}
	Student1(String name,char gender,String dob,String mailid)
	{
		this(name,gender,dob);
		this.mailid=mailid;
	}
	Student1(String name,char gender,String dob,String mailid,long contactnumber)
	{
		this(name,gender,dob);
		this.contactnumber=contactnumber;
	}
	public void DisplayDetails()
	{
		System.out.println("Name: "+name);
		System.out.println("Gender: "+gender);
		System.out.println("DOB: "+dob);
		System.out.println("MailId: "+mailid);
		System.out.println("contactnumber: "+contactnumber);
		System.out.println();
	}
}
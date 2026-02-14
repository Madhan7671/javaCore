class Student{
	String name,dob,mailid;
	char gender;
	long contactnumber;
	Student(String name,char gender,String dob)
	{
		this.name=name;
		this.gender=gender;
		this.dob=dob;
	}
	Student(String name,char gender,String dob,String mailid)
	{
		this.name=name;
		this.gender=gender;
		this.dob=dob;
		this.mailid=mailid;
	}
	Student(String name,char gender,String dob,String mailid,long contactnumber)
	{
		this.name=name;
		this.gender=gender;
		this.dob=dob;
		this.mailid=mailid;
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
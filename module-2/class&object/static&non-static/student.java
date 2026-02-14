class student{
	int id;
	String name,mailId;
	long contactNumber;
	static String city;
	static String state;
	static String country;
	public void displaydetails(){
		System.out.println("Student details");
		System.out.println("----------------");
		System.out.println("Id : "+id);
		System.out.println("Name : "+name);
		System.out.println("Mail Id : "+mailId);
		System.out.println("contactNumber : "+contactNumber);
		System.out.println("City : "+city);
		System.out.println("state : "+state);
		System.out.println("country : "+country);
		System.out.println();
	}
}
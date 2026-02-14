class Employee{
	int id;
	String name,mailId;
	long contactNumber;
	static String city,state,country;
	public void entry(){
		System.out.println("Employee entered into campus");
	}
	public void login()
	{
		System.out.println("Employee will login into the office");
	}
	public void shortBreak(){
		System.out.println("Employee went for a tea break");
	}
	public void longBreak(){
		System.out.println("Employee went for a lunch break");
	}
	public void meeting(){
		System.out.println("Employee has attended to the meeting");
	}
	public void logout()
	{
		System.out.println("Employee will logout from the office");
	}
	public void exit()
	{
		System.out.println("Employee will exit from the campus");
	}
}
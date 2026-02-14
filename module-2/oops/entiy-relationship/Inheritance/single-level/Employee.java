class Employee{
	int id;
	String name;
	String mailId;
	long contactNumber;
	static String city;
	static String state;
	static String country;
	public static void entry(){
		System.out.println("Employee entered into the campus");
	}
	public static void login(){
		System.out.println("Employee logged into the campus");
	}
	public static void shortBreak(){
		System.out.println("Employee  has a short break campus");
	}
	public static void meeting(){
		System.out.println("Employee has a meeting campus");
	}
	public static void longBreak(){
		System.out.println("Employee has a longbreak");
	}
	public static void logout(){
		System.out.println("Employee logged out");
	}
	public static void exit(){
		System.out.println("Employee exited from the campus");
	}
}
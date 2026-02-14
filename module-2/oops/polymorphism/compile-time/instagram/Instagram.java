class Instagram{
	public String username,password,mailid,captcha;
	public long contactnumber;
	int otp;
	public void login(String usename,String password)
	{
		this.username=username;
		this.password=password;
		System.out.println("Sucessfully logged into it");
	}
	public void login(String usename,String password,String captcha)
	{
		this.username=username;
		this.password=password;
		this.captcha=captcha;
		System.out.println("Sucessfully logged into it");
	}
	public void login(String mailid,int otp)
	{
		this.mailid=mailid;
		this.otp=otp;
		System.out.println("Sucessfully logged into it");
	}
	public void login(long contactnumber,int otp)
	{
		this.contactnumber=contactnumber;
		this.otp=otp;
		System.out.println("Sucessfully logged into it");
	}
}
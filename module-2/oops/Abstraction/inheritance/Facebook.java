class Facebook extends SoftwareApplication{
	@Override
	public void open()
	{
		System.out.println("Facebook opened");
	}
	@Override
	public void signUp()
	{
		System.out.println("Facebook signed up");
	}
	@Override
	public void signIn()
	{
		System.out.println("Facebook signed in");
	}
	@Override
	public void signOut()
	{
		System.out.println("facebook signed out");
	}
	@Override
	public void close()
	{
		System.out.println("Facebook is closed");
	}
}
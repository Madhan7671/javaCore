class JavaApplication{
	public static void execution()
	{
		Student s=new Student();
		System.out.println(s.getid());
		System.out.println(s.getname());
		s.setid(12);
		s.setname("madhan");
		System.out.println(s.getid());
		System.out.println(s.getname());
	}
}
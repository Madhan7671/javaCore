class JavaApplication{
	public static void execution()
	{
		// Concreate cc=new Concreate();
		// cc.nsm1();
		// cc.nsm2();

		// Textbook tb=new Textbook();
		// tb.read();

		// Notebook nb=new Notebook();
		// nb.write();

		Facebook fb=new Facebook();
		fb.open();
		fb.signUp();
		fb.signIn();
		fb.signOut();
		fb.close();

		System.out.println();

		Instagram insta=new Instagram();
		insta.open();
		insta.signUp();
		insta.signIn();
		insta.signOut();
		insta.close();
	}
}
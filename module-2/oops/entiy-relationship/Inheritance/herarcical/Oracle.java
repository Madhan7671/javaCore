class Oracle extends Database{
	public void DisplayOracleDbInfo(){
	System.out.println("Details of the database");
	System.out.println("-----------------------");
	System.out.println("URL :"+url);
	System.out.println("Username: "+username);
	System.out.println("password: "+password);
	System.out.println();
}
public void curdOperation()
{
	System.out.println("Programmer Generated Queries");
}

}
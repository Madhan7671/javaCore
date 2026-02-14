class JavaApplication{
	public static void execution(){
		Oracle or=new Oracle();
		or.url="www.oracle.com";
		or.username="aditya";
		or.password="aditya@143";
		or.DisplayOracleDbInfo();
		or.curdOperation();
		or.connection();
		or.disconnection();

		Mysql my=new Mysql();
		my.url="www.mysql.com";
		my.username="aditya";
		my.password="aditya@143";
		my.DisplayMysqlDbInfo();
		my.curdOperation();
		my.connection();
		my.disconnection();
	}
}
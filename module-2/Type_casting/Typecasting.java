class Typecasting{
	// public static void widening(){
	// 	int i=10;
	// 	System.out.println("the value of the i is: "+i);
	// 	System.out.println("the value of i afetr typecasting is: "+(double)(i));
	// }
	// public static void narrowing(){
	// 	double i=12.34;
	// 	System.out.println("the value of the i is: "+i);
	// 	System.out.println("the value of i afetr typecasting is: "+(int)(i));
	// }

	//generic container
	Employee emp;
	emp.entry();
	emp.login();
	emp.logout();
	//specific container
	SoftwareDeveloper sd=(SoftwareDeveloper)emp;
	sd.employeeInfo();
	sd.task();
	sd.reverseKT();
	System.out.println();

	SoftwareTesting st=(SoftwareTesting)emp;
	st.employeeInfo();
	st.task();
	st.reverseKT();
	System.out.println();
}
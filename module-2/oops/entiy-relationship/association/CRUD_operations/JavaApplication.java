class JavaApplication
{
	public static void execution()
	{
		Student student=new Student(1,"sai","sai@gmail.com",1234566677);
		student.displayStudentDetails();
		Project project=new Project(1,"E-commerace","java based web application");
		project.displayProjectInfo();
		student.CreateProject(project);
		// Project project2=new Project(2,"A-commerace","Mern based web application");
		// Project project3=new Project(3,"B-commerace","dotnet based web application");
		// student.CreateProject(project2);
		// student.CreateProject(project3);
		student.readProject();
		student.UpdateProject(1,"Airlines_management","java script web application");
		student.deleteProject(1);
	}
}
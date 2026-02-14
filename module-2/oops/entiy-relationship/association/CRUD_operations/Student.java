class Student{
	private int id;
	private String name;
	private String mailId;
	private long ContactNumber;
	private Project project;
	public Student(){

	}
	public Student(int id,String name,String mailId,long ContactNumber)
	{
		this.id=id;
		this.mailId=mailId;
		this.name=name;
		this.ContactNumber=ContactNumber;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getmailId()
	{
		return mailId;
	}
	public void setmailId(String mailId)
	{
		this.mailId=mailId;
	}
	public Project getProject()
	{
		return project;
	}
	public void setProject(Project project)
	{
		this.project=project;
	}
	public void displayStudentDetails()
	{
		System.out.println("Student details");
		System.out.println("---------------");
		System.out.println("Id: "+getId());
		System.out.println("Name: "+getName());
		System.out.println();
	}
	public void CreateProject(Project project)
	{
		if(this.getProject()==null)
		{
			setProject(project);
			System.out.println("project created sucessfully");
		}
		else{
			System.out.println("project is not created");
		}
	}
	public void readProject()
	{
		if(this.getProject()!=null)
		{
			this.getProject().displayProjectInfo();
			System.out.println("Projects are displayed");
		}
		else{
			System.out.println("projects are not there");
		}
	}
	public void UpdateProject(int id,String name,String description)
	{
		if(id>0 && name!=null && description!=null)
		{
			if(this.getProject().getId()==id)
			{
				this.getProject().setName(name);
				this.getProject().setDescription(description);
				System.out.println("Project updated");
			}
			else{
				System.out.println("Project not updated");
			}
		}
		else{
			System.out.println("Invalid");
		}
	}
	public void deleteProject(int id)
	{
		if(id>0)
		{
			if(this.getProject().getId()==id)
			{
				this.setProject(null);
				System.out.println("Project is deleted");
			}
			else{
				System.out.println("Project is not deleted");
			}
		}
		else{
			System.out.println("Invalid data");
		}
	}
}
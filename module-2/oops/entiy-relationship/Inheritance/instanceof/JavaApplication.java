class JavaApplication{
	public static void execution(){
		Parent parent=new Parent();
		Child child=new Child();
		System.out.println(parent instanceof Child);
		System.out.println(child instanceof Parent);
	}
}
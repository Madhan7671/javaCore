class Ifstatement{
	public static void main(String[] args) {
		System.out.println("statement1");
		if(true)
		{
			System.out.println("statement2");
		}
		System.out.println("statement3");
		System.out.println();
		System.out.println("statement1");
		if(false){
			System.out.println("statement2");
		}
		System.out.println("statement3");
	}
}
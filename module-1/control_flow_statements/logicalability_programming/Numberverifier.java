class Numberverifier{
	public static void main(String[] args) {
		int n=4;
		if(n>0 && (n%2)==0)
		{
			System.out.println("positive even number");
		}
		else if(n<0 && (n%2)==0)
		{
			System.out.println("negative even number");
		}
		else if(n>0 && (n%2)!=0)
		{
			System.out.println("positive odd number");
		}
		else if(n<0 && (n%2)!=0)
		{
			System.out.println("negative odd number");
		}
		else{
			System.out.println("it's neutral");
		}
	}
}
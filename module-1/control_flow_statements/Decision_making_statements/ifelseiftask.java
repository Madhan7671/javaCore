class ifelseiftask{
	public static void main(String[] args) {
		char ch='R';
		if(ch=='R' || ch=='r')
		{
			System.out.println("Please stop! Have some patience");
		}
		else if(ch=='Y' || ch=='y')
		{
			System.out.println("wait for a while you are about to Go");
		}
		else if(ch=='G' || ch=='g')
		{
			System.out.println("You can go now");
		}
		else{
			System.out.println("Do whatever you want");
		}
	}
}
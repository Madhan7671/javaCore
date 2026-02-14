import java.util.*;
class neon{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int digitsum=0;
		int sq=n*n;
		int x=n;
		while(sq>0)
		{
			int digit=sq%10;
			digitsum+=digit;
			sq/=10;
		}
		if(x==digitsum)
		{
			System.out.println("It is neon number");
		}
		else{
			System.out.println("It is not a neon number");
		}
	}
}
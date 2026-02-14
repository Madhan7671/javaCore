import java.util.*;
class palindromeprime{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		boolean isprime=true;
		boolean ispalin=false;
		int re=0;
		int x=n;
		while(n>0){
			int digit=n%10;
			re=re*10 +digit;
			n/=10;
		}
		if(re==x)
		{
			ispalin=true;
		}
		for(int i=2;i*i<=re;i++)
		{
			if(re%i==0)
			{
				isprime=false;
				break;
			}
		}
		if(isprime && ispalin)
		{
			System.out.println("It's a prime palindrome number");
		}
		if(!isprime && ispalin)
		{
			System.out.println("It's a composite palindrom number");
		}
		if(!ispalin)
		{
			System.out.println("It's not palindrom number");
		}
	}
}
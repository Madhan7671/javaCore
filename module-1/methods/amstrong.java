import java.util.*;
class amstrong{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int digitsum=0;
		int x=n;
		int a=n;
		int count=0;
		while(a>0)
		{
			int digit=a%10;
			count++;
			a/=10;
		}
		while(n>0)
		{
			int digit=n%10;
			digitsum+=(int)(Math.pow(digit,count));
			n/=10;
		}
		if(x==digitsum)
		{
			System.out.println("It's amstrong number");
		}
		else{
			System.out.println("It's not a amstrong number");
		}
	}
}
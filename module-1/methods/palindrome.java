import java.util.*;
class palindrome{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=n;
		int res=0;
		while(n>0)
		{
			int digit=n%10;
			res=res*10+digit;
			n/=10;
		}
		if(res==a)
		{
			System.out.println("It's a palindrom");
		}
		else{
			System.out.println("It's not a palindrome number");
		}
	}
}
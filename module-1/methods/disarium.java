import java.util.*;
class disarium{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=n;
		int count=0;
		int x=n;
		int digitsum=0;
		while(x>0)
		{
			int digit=x%10;
			count++;
			x/=10;
		}
		while(n>0)
		{
			int digit=n%10;
			digitsum+=(int)(Math.pow(digit,count));
			count--;
			n/=10;
		}
		if(digitsum==a)
		{
			System.out.println("It's disarium number");
		}
		else{
			System.out.println("It's not a disarium number");
		}
	}
}
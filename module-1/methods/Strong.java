import java.util.*;
class Strong{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int x=n;
		int factsum=0;
		while(n>0)
		{
			int digit=n%10;
			int fact=1;
			for(int i=digit;i>=1;i--)
			{
				fact*=i;
			}
			factsum+=fact;
			n/=10;
		}
		if(factsum==x)
		{
			System.out.println("It's a strong number");
		}
		else{
			System.out.println("It's not a strong number");
		}
	}
}
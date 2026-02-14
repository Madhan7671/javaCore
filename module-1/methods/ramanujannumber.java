import java.util.*;
class ramanujannumber{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=n;
		int digitsum=0;
		while(n>0)                                                                   // ramanujan number - digitsum * digitsumreverse == n
		{
			int digit=n%10;
			digitsum+=digit;
			n/=10;
		}
		int rev=0;
		int digitsum2=digitsum;
		while(digitsum>0)
		{
			int digit=digitsum%10;
			rev=rev*10+digit;
			digitsum/=10;
		}
		if((digitsum2*rev)==a)
		{
			System.out.println("It's a ramanujan number");
		}
		else{
			System.out.println("It's not a ramanujan number");
		}
	}
}
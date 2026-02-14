import java.util.*;
class special{
	public static void main(String[] args) {
		int digitsum=0;
		int digitproduct=1;
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=n;
		while(n>0)
		{
			int digit=n%10;
			digitsum+=digit;
			digitproduct*=digit;
			n/=10;
		}
		if((digitsum+digitproduct)==a)
		{
			System.out.println("it is the special number");
		}
		else{
			System.out.println("no it is not a special number");
		}
	}
}
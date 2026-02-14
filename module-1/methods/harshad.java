import java.util.*;
class harshad{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int digitsum=0;
		while(n>0)
		{
			int digit=n%10;
			digitsum+=digit;
			n/=10;
		}
		if(n%digitsum==0)
		{
			System.out.println("It is harsad number");
		}
		else{
			System.out.println("It is not a harsad number");
		}
	}
}
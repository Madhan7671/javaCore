import java.util.*;
class factorial{
	public static void main(String[] args) {
		int fact=1;
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=n;i>=1;i--)
		{
			fact*=i;
		}
		System.out.println("the factorial of the number "+n+" is: "+fact);
	}
}
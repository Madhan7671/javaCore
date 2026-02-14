import java.util.*;
class typeofnumber{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number to check: ");
		int n=sc.nextInt();
		int count=0;
		if(n>0)
		{
		for(int i=1;i<n;i++)
		{
			if(n%i==0){
			count+=i;
			}
		}
		if(count<n)
		{
			System.out.println("Deficient Number");
		}
		else if(count>n)
		{
			System.out.println("Abundant Number");
		}
		else{
			System.out.println("Prefect Number");
		}}
		else{
			System.out.println("It is negative number");
		}
	}
}
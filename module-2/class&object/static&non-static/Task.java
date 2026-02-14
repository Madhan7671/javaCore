import java.util.*;
class Task{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int a=sc.nextInt();
		System.out.println("Square of the number: "+a*a);
		System.out.println("Cube of the number: "+a*a*a);
		int low=0;
		int ans=0;
		int high=a;
		while(low<=high)
		{
			int mid=((low+high)/2);
			if((long)(mid*mid)<=a)
			{
				ans=mid;
				low=mid+1;
			}
			else{
				high=mid-1;
			}
		}
		System.out.println("sqrt of the number is: "+ans);

		low=0;
		high=a;
		ans=0;
		while(low<=high)
		{
			int mid=(low+high)/2;
			if((long)(mid*mid*mid)<=a)
			{
				ans=mid;
				low=mid+1;
			}
			else{
				high=mid-1;
			}
		}
		System.out.println("cube root of the number is: "+ans);
	}
}
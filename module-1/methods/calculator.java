import java.util.*;
class calculator{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		boolean flag=true;
		do{
		    System.out.println("Enter the first number: ");
		    int a=sc.nextInt();
		    System.out.println("Select your choice");
		    System.out.println("1.Addition");
		    System.out.println("2.Substraction");
		    System.out.println("3.Multiplication");
		    System.out.println("4.Division");
		    System.out.println("5.Exit");
		    int choice=sc.nextInt();
		    if(choice==5)
		    {
		    	flag =false;
		    	System.out.println("Thank you vist again");
		    	break;
		    }
		    System.out.println("Enter the second number: ");
		    int b=sc.nextInt();
			switch(choice){
			case 1:
				System.out.println(Math.addExact(a,b));
				break;
			case 2:
				System.out.println(Math.subtractExact(a,b));
				break;
			case 3:
				System.out.println(Math.multiplyExact(a,b));
				break;
			case 4:
				System.out.println(a/b);
				break;
			default:
				System.out.println("You made the wrong choice");
			}
		}while(flag);
	}
}
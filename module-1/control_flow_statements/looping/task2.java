class task2{
	public static void main(String[] args) {
		//autobiographical number
		int a;
		int digitcount=0;
		int digitsum=0;
		int digitproduct=1;
		int evendigitcount=0;
		int odddigitcount=0;
		int evendigitsum=0;
		int odddigitsum=0;
		while(a>0)
		{
			int digit=a%10;
			digitcount++;
			digitsum+=digit;
			digitproduct*=digit;
			if(digit%2==0)
			{
				evendigitcount++;
				evendigitsum+=digit;
			}
			else{
				odddigitcount++;
				odddigitsum+=digit;
			}
			a/=10;
		}
		System.out.println((digitsum==digitcount)?"autobiographical number":"no");
		System.out.println((digitsum==digitproduct)?"spy number":"no");
		System.out.println((evendigitcount==odddigitcount)?"beautiful number":"no");
		System.out.println((evendigitsum==odddigitsum)?"super number":"no");
	}
}
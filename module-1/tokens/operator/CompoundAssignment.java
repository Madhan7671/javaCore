class CompoundAssignment{
	public static void main(String[] args) {
		int i=100;
		System.out.println("content of i is: "+(i+=25));
		System.out.println("content of i is: "+(i-=25));
		System.out.println("content of i is: "+(i*=25));
		System.out.println("content of i is: "+(i/=25));
	}
}
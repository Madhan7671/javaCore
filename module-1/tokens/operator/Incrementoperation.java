class Incrementoperation{
	public static void main(String[] args) {
		int i=10;
		System.out.println("content of i is : "+i);
		int j=20;
		System.out.println("content of j is : "+j);
		int in=++i - j++ + i++ - ++j;
		System.out.println(in);
		System.out.println("the value of i is : "+i);
		System.out.println("the value of j is : "+j);
	}
}
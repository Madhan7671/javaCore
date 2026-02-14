class Numberdisplayer{
	public static void numbers(int s,int e)
	{
		if(s<e)
		{
			for(int i=s;i<=e;i++)
			{
				System.out.print(i+" ");
			}
		}
		else if(s>e)
		{
			for(int i=e;i<=s;i++)
			{
				System.out.print(i+" ");
			}
		}
		else{
			System.out.println(s);
		}
	}
}
class Pattern_2
{
	public static void main(String[]args)
	{
		int k=0;
		for(int i=0;i<5;i++)
		{
			for(int j=0;j<=k;j++)
			{	
				System.out.print("  ");
			}			
			for(int b=5-k;b>0;b--)
			{
				System.out.print("* ");
			}
			k++;
			System.out.println();
		}
	}
}
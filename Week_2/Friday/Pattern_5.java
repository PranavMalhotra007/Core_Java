class Pattern_5
{
	public static void main(String[]args)
	{
		int k=4;
		int odd = 1;
		for(int i=0;i<5;i++)
		{
			for(int j=0;j<=k;j++)
			{	
				System.out.print("  ");
			}			
			for(int b=odd;b>0;b--)
			{
				System.out.print("* ");
			}
			k--;
			odd = odd+2;
			System.out.println();
			
		}
	}
}
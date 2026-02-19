class Pattern_8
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
			int f = 1;		
			for(int b=5-k;b>0;b--)
			{
				System.out.print(b+" ");
				
			}
			for(int m=2;m<=5-k;m++)
			{
				System.out.print(m+" ");
			}
			k++;						
			System.out.println();
			
		}
	}
}
class Pattern_1
{
	public static void main(String[]args)
	{
		int k =1;
		for(int i=0;i<5;i++)
		{
			for(int j=5-k;j>=0;j--)
			{	
				System.out.print("  ");
			}
			int d  = 5;
			for(int b = 0;b<k;b++)
			{
				System.out.print((d--)+" ");
			}
			k++;
			System.out.println();
		}
	}
}
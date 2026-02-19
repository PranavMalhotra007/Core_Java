class Pattern_7
{
	public static void main(String[]args)
	{
		int k=0;
		int odd = 1;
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
			/*for(int m=5-k-1;m>0;m--)
			{
				System.out.print(f+" ");
				if(f==1)f=0;
				else f=1;
			}*/
			k++;						
			System.out.println();
			
		}
	}
}
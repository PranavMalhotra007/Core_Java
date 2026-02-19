class Sum_Of_Squares_Even
{
	public static void main(String[]args)
	{
		int sum = 0;
		for(int i=1;i<=100;i++)
		{
			if(i%2==0)
				sum+=(i*i);			
		}
		System.out.println("Sum is "+sum);
	}
}
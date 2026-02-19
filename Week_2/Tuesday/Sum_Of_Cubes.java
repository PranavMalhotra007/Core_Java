class Sum_Of_Cubes
{
	public static void main(String[]args)
	{
		long sum = 0;
		for(int i=1;i<=100;i++)
		{
			sum+=(i*i*i);			
		}
		System.out.println("Sum is "+sum);
	}
}
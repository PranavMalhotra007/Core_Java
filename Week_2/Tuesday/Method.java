class Method
{
	public static void main(String[]args)
	{
		System.out.println("------------------Program Starts-----------------------");
		sum();
		if(add(50,55)>100)
			System.out.println("Pass");
		else
			System.out.println("Fail");
		System.out.println("-------------------Program Ends-----------------------");
	}
	public static void sum()
	{
		int a = 10;
		int b = 20;
		System.out.println(a+b);
	}
	public static int add(int a,int b)
	{
		int sum = a+b;
		//System.out.println("Sum is "+sum);
		//return 2000;
		//return sum;
		return a+b;
	}

}
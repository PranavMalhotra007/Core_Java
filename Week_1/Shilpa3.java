class Shilpa3 
{
	public static void main(String[] args) 
	{
		int a = 10;
		int b = 20;
		 
		//with temp;
		
		int temp = a;
		a=b;
		b=temp;
		System.out.println(a+" "+b);
		
		//without temp
		
		a = a^b;
		b = a^b;
		a = a^b;
		System.out.println(a+" "+b);
	}
}

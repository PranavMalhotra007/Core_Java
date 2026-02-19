import java.util.Scanner;
class Fibonacci
{
	public static void main(String[]args)
	{
		//int count = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:-");
		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		System.out.print("0 1 ");
		for(int i=2;i<=n;i++)
		{
			int temp = a+b;
			a = b;
			b = temp;
			System.out.print(temp+" ");
			
		}
		//System.out.println("\nTotal Number is "+count);
		sc.close();
	}
}
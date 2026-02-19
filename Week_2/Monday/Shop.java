import java.util.Scanner;
class Shop
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. of T-Shirts:-");
		int n = sc.nextInt();
		double ans = n*200;
		if(ans>=1000)
		{
			System.out.println("You are eligible for 10% discount");
			ans = ans*0.9;
		}
		else
			System.out.println("You are not eligible for 10% discount");
		System.out.println("Your Bill is "+ans);
		sc.close();
	}
}
import java.util.Scanner;
class Bonus
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. of Years of Service");
		int years = sc.nextInt();
		System.out.println("Enter Your Salary Amount:-");
		double salary = sc.nextDouble();
		if(years>=5)
		{
			System.out.println("You are eligible for Bonus");
			salary=salary*0.05;
			System.out.println("Your Bonus is "+salary);
		}
		else
			System.out.println("You are not eligible for Bonus");
		sc.close();
	}
}